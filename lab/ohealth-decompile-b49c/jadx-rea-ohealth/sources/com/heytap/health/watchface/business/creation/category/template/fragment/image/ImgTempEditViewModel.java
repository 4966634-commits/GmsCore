package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Region;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.FileProvider;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiuint.open.wallpaper.WallPaperMattingClient;
import com.oplus.aiuint.open.wallpaper.plugin.WallPaperMattingResult;
import com.oplus.aiunit.livephotomatting.data.ImageMattingResultData;
import com.oplus.aiunit.livephotomatting.data.ImageMattingResultRspData;
import com.oplus.aiunit.livephotomatting.request.CancelRequest;
import com.oplus.aiunit.livephotomatting.request.ImageMattingRequest;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.n1;
import com.oplus.aiunit.vision.p1a;
import com.oplus.aiunit.vision.q1;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.u1n;
import com.oplus.aiunit.vision.v1n;
import com.oplus.aiunit.vision.w3a;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u0091\u00012\u00020\u0001:\b\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u001e\u0010\u001bJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fH\u0002¢\u0006\u0004\b(\u0010#J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b+\u0010,J%\u00100\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010-\u001a\u00020 2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J*\u00108\u001a\u0004\u0018\u0001072\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b8\u00109J5\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;2\u0014\u0010:\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u001f\u0018\u00010\u001f2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010@\u001a\u0004\u0018\u00010\r2\b\u0010?\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b@\u0010\u001dJ\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ#\u0010B\u001a\u0004\u0018\u00010\u00112\u0006\u0010?\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bB\u0010CJ)\u0010E\u001a\u0004\u0018\u00010\u00112\f\u0010D\u001a\b\u0012\u0004\u0012\u00020<0;2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020 2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bG\u0010HJ=\u0010O\u001a\u00020N2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010M\u001a\u00020LH\u0000¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0014¢\u0006\u0004\bQ\u0010\nJ\u0015\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u0011¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010{\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\bx\u0010o\u001a\u0004\by\u0010zR\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020}0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR#\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020}0\u0081\u00018\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", zzfjs.zzaA, "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "M", "()V", "Landroid/net/Uri;", "uri", "Landroid/graphics/Bitmap;", "G", "(Landroid/net/Uri;)Landroid/graphics/Bitmap;", TypedValues.AttributesType.S_FRAME, "", "slotKey", "templateSaveDirPath", "X", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", TtmlNode.ATTR_TTS_ORIGIN, "sourceUri", "outputDirPath", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$c;", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "S", "", "Ljava/io/File;", "files", UserInfo.SEX_FEMALE, "(Ljava/util/List;)V", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$a;", "P", "(Ljava/lang/String;Landroid/graphics/Bitmap;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$a;", "uris", "R", "", "", "D", "()Ljava/util/Map;", "outputDir", "", DataCollection.COUNT, ExifInterface.LONGITUDE_EAST, "(Ljava/io/File;I)Ljava/util/List;", "Lcom/oplus/aiunit/vision/n1;", "client", "Lcom/oplus/aiunit/livephotomatting/request/ImageMattingRequest;", "request", "requestId", "Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;", UserInfo.SEX_OTHER, "(Lcom/oplus/aiunit/vision/n1;Lcom/oplus/aiunit/livephotomatting/request/ImageMattingRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "strokeCoords", "", "Landroid/graphics/PointF;", "Z", "(Ljava/util/List;Landroid/graphics/Bitmap;)[Landroid/graphics/PointF;", "bitmap", "N", "L", ExifInterface.LONGITUDE_WEST, "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/lang/String;", "points", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "([Landroid/graphics/PointF;Ljava/lang/String;)Ljava/lang/String;", "Q", "(Ljava/lang/String;)Ljava/io/File;", "saveDirPath", "templateRootDirPath", "fallbackBgShadeMaskPath", "", "isMultiTemplate", "Lcom/oplus/aiunit/vision/hgo;", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/hgo;", "onCleared", "videoContentKey", "Y", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/app/Application;", "H", "()Landroid/app/Application;", "j", "Landroidx/lifecycle/SavedStateHandle;", "getStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "k", "Lcom/oplus/aiunit/vision/n1;", "mMattingClient", "Lcom/oplus/aiuint/open/wallpaper/WallPaperMattingClient;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiuint/open/wallpaper/WallPaperMattingClient;", "mWallpaperMattingClient", "Lcom/oplus/aiunit/vision/v1n;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/Lazy;", "I", "()Lcom/oplus/aiunit/vision/v1n;", "strokeStrategy", "Lkotlinx/coroutines/Job;", "n", "Lkotlinx/coroutines/Job;", "strokeRequestJob", "o", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/qnm;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/qnm;", "maskGateTemplate", "Lcom/oplus/aiunit/vision/itm;", "q", "Lcom/oplus/aiunit/vision/itm;", "maskGateFrame", "r", "K", "()Ljava/lang/String;", "TAG", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", CmcdData.STREAMING_FORMAT_SS, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_uiState", "Lkotlinx/coroutines/flow/StateFlow;", "t", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "uiState", "u", "Ljava/lang/Object;", "fgOpaqueRegionLock", "Landroid/graphics/Region;", "v", "Landroid/graphics/Region;", "fgOpaqueRegionCache", "w", "Landroid/graphics/Bitmap;", "fgOpaqueRegionCacheBitmap", "x", "b", "c", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImgTempEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1806:1\n1#2:1807\n1#2:1890\n230#3,5:1808\n230#3,5:1813\n230#3,5:1818\n230#3,5:1823\n230#3,5:1828\n230#3,5:1833\n230#3,5:1897\n230#3,5:1902\n230#3,5:1907\n230#3,5:1912\n230#3,5:1917\n230#3,5:1922\n230#3,5:1927\n3829#4:1838\n4344#4,2:1839\n13537#4,3:1932\n1999#5,14:1841\n1563#5:1855\n1634#5,3:1856\n1869#5,2:1859\n1869#5,2:1861\n1869#5,2:1863\n1563#5:1865\n1634#5,3:1866\n1617#5,9:1880\n1869#5:1889\n1870#5:1891\n1626#5:1892\n351#6,11:1869\n37#7:1893\n36#7,3:1894\n*S KotlinDebug\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel\n*L\n1315#1:1890\n234#1:1808,5\n419#1:1813,5\n600#1:1818,5\n607#1:1823,5\n620#1:1828,5\n627#1:1833,5\n1380#1:1897,5\n1392#1:1902,5\n1400#1:1907,5\n1411#1:1912,5\n1430#1:1917,5\n1453#1:1922,5\n1473#1:1927,5\n691#1:1838\n691#1:1839,2\n1538#1:1932,3\n692#1:1841,14\n1178#1:1855\n1178#1:1856,3\n1185#1:1859,2\n1214#1:1861,2\n1253#1:1863,2\n1272#1:1865\n1272#1:1866,3\n1315#1:1880,9\n1315#1:1889\n1315#1:1891\n1315#1:1892\n1284#1:1869,11\n1320#1:1893\n1320#1:1894,3\n*E\n"})
/* loaded from: classes2.dex */
public final class ImgTempEditViewModel extends AndroidViewModel {
    public static final int y = 8;

    @NotNull
    public static final String z = "template";

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Application app;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final SavedStateHandle stateHandle;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public n1 mMattingClient;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public WallPaperMattingClient mWallpaperMattingClient;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy strokeStrategy;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Job strokeRequestJob;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String templateSaveDirPath;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public qnm maskGateTemplate;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TemplateFrameItem maskGateFrame;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<UIEditData> _uiState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<UIEditData> uiState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Object fgOpaqueRegionLock;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Region fgOpaqueRegionCache;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public Bitmap fgOpaqueRegionCacheBitmap;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$1", f = "ImgTempEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImgTempEditViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ImgTempEditViewModel.this.L();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$a;", "", "Landroid/net/Uri;", "uri", "Ljava/io/File;", "tempFile", "<init>", "(Landroid/net/Uri;Ljava/io/File;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "b", "()Landroid/net/Uri;", "Ljava/io/File;", "()Ljava/io/File;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$a, reason: from toString */
    public static final /* data */ class CloudMattingSource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final File tempFile;

        public CloudMattingSource(@NotNull Uri uri, @Nullable File file) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.tempFile = file;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final File getTempFile() {
            return this.tempFile;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloudMattingSource)) {
                return false;
            }
            CloudMattingSource cloudMattingSource = (CloudMattingSource) other;
            return Intrinsics.areEqual(this.uri, cloudMattingSource.uri) && Intrinsics.areEqual(this.tempFile, cloudMattingSource.tempFile);
        }

        public int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            File file = this.tempFile;
            return iHashCode + (file == null ? 0 : file.hashCode());
        }

        @NotNull
        public String toString() {
            return "CloudMattingSource(uri=" + this.uri + ", tempFile=" + this.tempFile + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$c;", "", "Landroid/graphics/Bitmap;", "resultBitmap", "", "resultBitmapPath", "maskPath", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "getResultBitmap", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "getResultBitmapPath", "c", "getMaskPath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$c, reason: from toString */
    public static final /* data */ class MattingPersistResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap resultBitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String resultBitmapPath;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String maskPath;

        public MattingPersistResult(@Nullable Bitmap bitmap, @Nullable String str, @Nullable String str2) {
            this.resultBitmap = bitmap;
            this.resultBitmapPath = str;
            this.maskPath = str2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MattingPersistResult)) {
                return false;
            }
            MattingPersistResult mattingPersistResult = (MattingPersistResult) other;
            return Intrinsics.areEqual(this.resultBitmap, mattingPersistResult.resultBitmap) && Intrinsics.areEqual(this.resultBitmapPath, mattingPersistResult.resultBitmapPath) && Intrinsics.areEqual(this.maskPath, mattingPersistResult.maskPath);
        }

        public int hashCode() {
            Bitmap bitmap = this.resultBitmap;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            String str = this.resultBitmapPath;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.maskPath;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MattingPersistResult(resultBitmap=" + this.resultBitmap + ", resultBitmapPath=" + this.resultBitmapPath + ", maskPath=" + this.maskPath + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b0\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJÌ\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b2\u00101R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010/\u001a\u0004\b.\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010#R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b:\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u0010+\u001a\u0004\b<\u0010-R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b7\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bD\u0010+\u001a\u0004\bE\u0010-R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bF\u0010/\u001a\u0004\bG\u00101R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bH\u0010/\u001a\u0004\bI\u00101R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010/\u001a\u0004\b3\u00101R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00198\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "Landroid/graphics/Bitmap;", "dofBitmap", "", "dof", "dofUserPreferred", "cutout", "", "bgColor", "bgToneIndex", "bgColorPickSource", "videoPreviewFrame", "Lcom/oplus/aiunit/vision/w3a;", "dofMaskRiskSegments", "", "dofMaskExteriorProbes", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "borderDofBitmap", "strokeRendering", "staticMattingLoading", "strokeCapabilitySupported", "", "supportedStrokeStyles", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;ZZZLjava/lang/Integer;IILandroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/w3a;[ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Landroid/graphics/Bitmap;ZZZLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;ZZZLjava/lang/Integer;IILandroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/w3a;[ILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Landroid/graphics/Bitmap;ZZZLjava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "Landroid/graphics/Bitmap;", "e", "()Landroid/graphics/Bitmap;", "c", "Z", "d", "()Z", "getDofUserPreferred", "f", "Ljava/lang/Integer;", "getBgColor", "()Ljava/lang/Integer;", "g", "I", "getBgToneIndex", "getBgColorPickSource", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getVideoPreviewFrame", "j", "[I", "getDofMaskExteriorProbes", "()[I", "k", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", CmcdData.STREAM_TYPE_LIVE, "getBorderDofBitmap", CmcdData.OBJECT_TYPE_MANIFEST, "getStrokeRendering", "n", "getStaticMattingLoading", "o", TtmlNode.TAG_P, "Ljava/util/List;", "getSupportedStrokeStyles", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$d, reason: from toString */
    public static final /* data */ class UIEditData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final TemplateImageItem template;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap dofBitmap;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dof;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean dofUserPreferred;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean cutout;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer bgColor;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int bgToneIndex;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int bgColorPickSource;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap videoPreviewFrame;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final int[] dofMaskExteriorProbes;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateStrokeParams strokeParams;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap borderDofBitmap;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean strokeRendering;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean staticMattingLoading;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean strokeCapabilitySupported;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> supportedStrokeStyles;

        public UIEditData() {
            this(null, null, false, false, false, null, 0, 0, null, null, null, null, null, false, false, false, null, 131071, null);
        }

        public static /* synthetic */ UIEditData b(UIEditData uIEditData, TemplateImageItem templateImageItem, Bitmap bitmap, boolean z, boolean z2, boolean z3, Integer num, int i, int i2, Bitmap bitmap2, w3a w3aVar, int[] iArr, TemplateStrokeParams templateStrokeParams, Bitmap bitmap3, boolean z4, boolean z5, boolean z6, List list, int i3, Object obj) {
            w3a w3aVar2;
            List list2;
            boolean z7;
            TemplateImageItem templateImageItem2;
            UIEditData uIEditData2;
            boolean z8;
            Bitmap bitmap4;
            boolean z9;
            boolean z10;
            boolean z11;
            Integer num2;
            int i4;
            int i5;
            Bitmap bitmap5;
            w3a w3aVar3;
            int[] iArr2;
            TemplateStrokeParams templateStrokeParams2;
            Bitmap bitmap6;
            boolean z12;
            TemplateImageItem templateImageItem3 = (i3 & 1) != 0 ? uIEditData.template : templateImageItem;
            Bitmap bitmap7 = (i3 & 2) != 0 ? uIEditData.dofBitmap : bitmap;
            boolean z13 = (i3 & 4) != 0 ? uIEditData.dof : z;
            boolean z14 = (i3 & 8) != 0 ? uIEditData.dofUserPreferred : z2;
            boolean z15 = (i3 & 16) != 0 ? uIEditData.cutout : z3;
            Integer num3 = (i3 & 32) != 0 ? uIEditData.bgColor : num;
            int i6 = (i3 & 64) != 0 ? uIEditData.bgToneIndex : i;
            int i7 = (i3 & 128) != 0 ? uIEditData.bgColorPickSource : i2;
            Bitmap bitmap8 = (i3 & 256) != 0 ? uIEditData.videoPreviewFrame : bitmap2;
            if ((i3 & 512) != 0) {
                uIEditData.getClass();
                w3aVar2 = null;
            } else {
                w3aVar2 = w3aVar;
            }
            int[] iArr3 = (i3 & 1024) != 0 ? uIEditData.dofMaskExteriorProbes : iArr;
            TemplateStrokeParams templateStrokeParams3 = (i3 & 2048) != 0 ? uIEditData.strokeParams : templateStrokeParams;
            Bitmap bitmap9 = (i3 & 4096) != 0 ? uIEditData.borderDofBitmap : bitmap3;
            boolean z16 = (i3 & 8192) != 0 ? uIEditData.strokeRendering : z4;
            TemplateImageItem templateImageItem4 = templateImageItem3;
            boolean z17 = (i3 & 16384) != 0 ? uIEditData.staticMattingLoading : z5;
            boolean z18 = (i3 & 32768) != 0 ? uIEditData.strokeCapabilitySupported : z6;
            if ((i3 & 65536) != 0) {
                z7 = z18;
                list2 = uIEditData.supportedStrokeStyles;
                z8 = z17;
                bitmap4 = bitmap7;
                z9 = z13;
                z10 = z14;
                z11 = z15;
                num2 = num3;
                i4 = i6;
                i5 = i7;
                bitmap5 = bitmap8;
                w3aVar3 = w3aVar2;
                iArr2 = iArr3;
                templateStrokeParams2 = templateStrokeParams3;
                bitmap6 = bitmap9;
                z12 = z16;
                templateImageItem2 = templateImageItem4;
                uIEditData2 = uIEditData;
            } else {
                list2 = list;
                z7 = z18;
                templateImageItem2 = templateImageItem4;
                uIEditData2 = uIEditData;
                z8 = z17;
                bitmap4 = bitmap7;
                z9 = z13;
                z10 = z14;
                z11 = z15;
                num2 = num3;
                i4 = i6;
                i5 = i7;
                bitmap5 = bitmap8;
                w3aVar3 = w3aVar2;
                iArr2 = iArr3;
                templateStrokeParams2 = templateStrokeParams3;
                bitmap6 = bitmap9;
                z12 = z16;
            }
            return uIEditData2.a(templateImageItem2, bitmap4, z9, z10, z11, num2, i4, i5, bitmap5, w3aVar3, iArr2, templateStrokeParams2, bitmap6, z12, z8, z7, list2);
        }

        @NotNull
        public final UIEditData a(@Nullable TemplateImageItem template, @Nullable Bitmap dofBitmap, boolean dof, boolean dofUserPreferred, boolean cutout, @Nullable Integer bgColor, int bgToneIndex, int bgColorPickSource, @Nullable Bitmap videoPreviewFrame, @Nullable w3a dofMaskRiskSegments, @NotNull int[] dofMaskExteriorProbes, @NotNull TemplateStrokeParams strokeParams, @Nullable Bitmap borderDofBitmap, boolean strokeRendering, boolean staticMattingLoading, boolean strokeCapabilitySupported, @NotNull List<Integer> supportedStrokeStyles) {
            Intrinsics.checkNotNullParameter(dofMaskExteriorProbes, "dofMaskExteriorProbes");
            Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
            Intrinsics.checkNotNullParameter(supportedStrokeStyles, "supportedStrokeStyles");
            return new UIEditData(template, dofBitmap, dof, dofUserPreferred, cutout, bgColor, bgToneIndex, bgColorPickSource, videoPreviewFrame, dofMaskRiskSegments, dofMaskExteriorProbes, strokeParams, borderDofBitmap, strokeRendering, staticMattingLoading, strokeCapabilitySupported, supportedStrokeStyles);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getCutout() {
            return this.cutout;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getDof() {
            return this.dof;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Bitmap getDofBitmap() {
            return this.dofBitmap;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIEditData)) {
                return false;
            }
            UIEditData uIEditData = (UIEditData) other;
            return Intrinsics.areEqual(this.template, uIEditData.template) && Intrinsics.areEqual(this.dofBitmap, uIEditData.dofBitmap) && this.dof == uIEditData.dof && this.dofUserPreferred == uIEditData.dofUserPreferred && this.cutout == uIEditData.cutout && Intrinsics.areEqual(this.bgColor, uIEditData.bgColor) && this.bgToneIndex == uIEditData.bgToneIndex && this.bgColorPickSource == uIEditData.bgColorPickSource && Intrinsics.areEqual(this.videoPreviewFrame, uIEditData.videoPreviewFrame) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.dofMaskExteriorProbes, uIEditData.dofMaskExteriorProbes) && Intrinsics.areEqual(this.strokeParams, uIEditData.strokeParams) && Intrinsics.areEqual(this.borderDofBitmap, uIEditData.borderDofBitmap) && this.strokeRendering == uIEditData.strokeRendering && this.staticMattingLoading == uIEditData.staticMattingLoading && this.strokeCapabilitySupported == uIEditData.strokeCapabilitySupported && Intrinsics.areEqual(this.supportedStrokeStyles, uIEditData.supportedStrokeStyles);
        }

        /* renamed from: f, reason: from getter */
        public final boolean getStrokeCapabilitySupported() {
            return this.strokeCapabilitySupported;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final TemplateStrokeParams getStrokeParams() {
            return this.strokeParams;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final TemplateImageItem getTemplate() {
            return this.template;
        }

        public int hashCode() {
            TemplateImageItem templateImageItem = this.template;
            int iHashCode = (templateImageItem == null ? 0 : templateImageItem.hashCode()) * 31;
            Bitmap bitmap = this.dofBitmap;
            int iHashCode2 = (((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.dof)) * 31) + Boolean.hashCode(this.dofUserPreferred)) * 31) + Boolean.hashCode(this.cutout)) * 31;
            Integer num = this.bgColor;
            int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.bgToneIndex)) * 31) + Integer.hashCode(this.bgColorPickSource)) * 31;
            Bitmap bitmap2 = this.videoPreviewFrame;
            int iHashCode4 = (((((iHashCode3 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 961) + Arrays.hashCode(this.dofMaskExteriorProbes)) * 31) + this.strokeParams.hashCode()) * 31;
            Bitmap bitmap3 = this.borderDofBitmap;
            return ((((((((iHashCode4 + (bitmap3 != null ? bitmap3.hashCode() : 0)) * 31) + Boolean.hashCode(this.strokeRendering)) * 31) + Boolean.hashCode(this.staticMattingLoading)) * 31) + Boolean.hashCode(this.strokeCapabilitySupported)) * 31) + this.supportedStrokeStyles.hashCode();
        }

        @NotNull
        public String toString() {
            return "UIEditData(template=" + this.template + ", dofBitmap=" + this.dofBitmap + ", dof=" + this.dof + ", dofUserPreferred=" + this.dofUserPreferred + ", cutout=" + this.cutout + ", bgColor=" + this.bgColor + ", bgToneIndex=" + this.bgToneIndex + ", bgColorPickSource=" + this.bgColorPickSource + ", videoPreviewFrame=" + this.videoPreviewFrame + ", dofMaskRiskSegments=" + ((Object) null) + ", dofMaskExteriorProbes=" + Arrays.toString(this.dofMaskExteriorProbes) + ", strokeParams=" + this.strokeParams + ", borderDofBitmap=" + this.borderDofBitmap + ", strokeRendering=" + this.strokeRendering + ", staticMattingLoading=" + this.staticMattingLoading + ", strokeCapabilitySupported=" + this.strokeCapabilitySupported + ", supportedStrokeStyles=" + this.supportedStrokeStyles + ")";
        }

        public UIEditData(@Nullable TemplateImageItem templateImageItem, @Nullable Bitmap bitmap, boolean z, boolean z2, boolean z3, @Nullable Integer num, int i, int i2, @Nullable Bitmap bitmap2, @Nullable w3a w3aVar, @NotNull int[] dofMaskExteriorProbes, @NotNull TemplateStrokeParams strokeParams, @Nullable Bitmap bitmap3, boolean z4, boolean z5, boolean z6, @NotNull List<Integer> supportedStrokeStyles) {
            Intrinsics.checkNotNullParameter(dofMaskExteriorProbes, "dofMaskExteriorProbes");
            Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
            Intrinsics.checkNotNullParameter(supportedStrokeStyles, "supportedStrokeStyles");
            this.template = templateImageItem;
            this.dofBitmap = bitmap;
            this.dof = z;
            this.dofUserPreferred = z2;
            this.cutout = z3;
            this.bgColor = num;
            this.bgToneIndex = i;
            this.bgColorPickSource = i2;
            this.videoPreviewFrame = bitmap2;
            this.dofMaskExteriorProbes = dofMaskExteriorProbes;
            this.strokeParams = strokeParams;
            this.borderDofBitmap = bitmap3;
            this.strokeRendering = z4;
            this.staticMattingLoading = z5;
            this.strokeCapabilitySupported = z6;
            this.supportedStrokeStyles = supportedStrokeStyles;
        }

        public /* synthetic */ UIEditData(TemplateImageItem templateImageItem, Bitmap bitmap, boolean z, boolean z2, boolean z3, Integer num, int i, int i2, Bitmap bitmap2, w3a w3aVar, int[] iArr, TemplateStrokeParams templateStrokeParams, Bitmap bitmap3, boolean z4, boolean z5, boolean z6, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : templateImageItem, (i3 & 2) != 0 ? null : bitmap, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? false : z2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? null : num, (i3 & 64) != 0 ? -1 : i, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? null : bitmap2, (i3 & 512) != 0 ? null : w3aVar, (i3 & 1024) != 0 ? new int[0] : iArr, (i3 & 2048) != 0 ? new TemplateStrokeParams(false, 0, 0.0f, 0.0f, 0, 0, 63, null) : templateStrokeParams, (i3 & 4096) == 0 ? bitmap3 : null, (i3 & 8192) != 0 ? false : z4, (i3 & 16384) != 0 ? false : z5, (i3 & 32768) != 0 ? false : z6, (i3 & 65536) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ+\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$e", "Lcom/oplus/aiunit/vision/p1a;", "Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;", "data", "", "f", "(Lcom/oplus/aiunit/livephotomatting/data/ImageMattingResultRspData;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "", "errorCode", "", "errorMsg", "expends", "g", "(ILjava/lang/String;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements p1a {
        public final /* synthetic */ CancellableContinuation<ImageMattingResultRspData> a;
        public final /* synthetic */ ImgTempEditViewModel b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super ImageMattingResultRspData> cancellableContinuation, ImgTempEditViewModel imgTempEditViewModel) {
            this.a = cancellableContinuation;
            this.b = imgTempEditViewModel;
        }

        @Override // com.oplus.aiunit.vision.p1a
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.p1a
        public void b() {
        }

        @Override // com.oplus.aiunit.vision.p1a
        public void f(ImageMattingResultRspData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.a.isActive()) {
                this.a.resumeWith(Result.m4889constructorimpl(data));
            }
        }

        @Override // com.oplus.aiunit.vision.t41
        public void g(int errorCode, String errorMsg, String expends) {
            hnp.g(this.b.getTAG(), "createImageMatting onError code=" + errorCode + " msg=" + errorMsg);
            if (this.a.isActive()) {
                this.a.resumeWith(Result.m4889constructorimpl(null));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImgTempEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$requestCloudImageMatting$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1806:1\n1#2:1807\n*E\n"})
    public static final class f implements Function1<Throwable, Unit> {
        public final /* synthetic */ n1 j;
        public final /* synthetic */ String k;

        public f(n1 n1Var, String str) {
            this.j = n1Var;
            this.k = str;
        }

        public final void a(Throwable th) {
            n1 n1Var = this.j;
            String str = this.k;
            try {
                Result.Companion companion = Result.INSTANCE;
                CancelRequest cancelRequest = new CancelRequest();
                cancelRequest.setRequestId(str);
                Result.m4889constructorimpl(Boolean.valueOf(n1Var.q(cancelRequest)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel(@NotNull Application app, @NotNull SavedStateHandle stateHandle) {
        super(app);
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.app = app;
        this.stateHandle = stateHandle;
        this.strokeStrategy = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y4a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ImgTempEditViewModel.a0(this.i);
            }
        });
        this.TAG = "ImgTempEditViewModel";
        MutableStateFlow<UIEditData> MutableStateFlow = StateFlowKt.MutableStateFlow(new UIEditData(null, null, false, false, false, null, 0, 0, null, null, null, null, null, false, false, false, null, 131071, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        this.fgOpaqueRegionLock = new Object();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public static final v1n a0(ImgTempEditViewModel imgTempEditViewModel) {
        return u1n.a.a(imgTempEditViewModel.app);
    }

    public static /* synthetic */ VideoEditGateContext c0(ImgTempEditViewModel imgTempEditViewModel, String str, String str2, String str3, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imgTempEditViewModel.templateSaveDirPath;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return imgTempEditViewModel.b0(str, str2, str3, z2);
    }

    public final Map<String, Object> D() {
        return MapsKt.mapOf(TuplesKt.to("downSampleRate", 15), TuplesKt.to("imageScale", 100), TuplesKt.to("maxSubjectNum", 6), TuplesKt.to("needImageStrokeCoords", 1));
    }

    public final List<File> E(File outputDir, int count) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IntRange intRangeUntil = RangesKt.until(0, count);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            File file = new File(outputDir, "matting_back_" + jCurrentTimeMillis + "_" + ((IntIterator) it).nextInt() + ".png");
            if (!file.exists()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m4889constructorimpl(Boolean.valueOf(file.createNewFile()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
            }
            arrayList.add(file);
        }
        return arrayList;
    }

    public final void F(List<? extends File> files) {
        Object objM4889constructorimpl;
        for (File file : files) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if (file.exists()) {
                    file.delete();
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g(this.TAG, "delete matting temp failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    public final Bitmap G(Uri uri) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(this.app, uri);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
                AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                objM4889constructorimpl = Result.m4889constructorimpl(frameAtTime);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final Application getApp() {
        return this.app;
    }

    public final v1n I() {
        return (v1n) this.strokeStrategy.getValue();
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public final void L() {
        Object objM4889constructorimpl;
        if (!q1.g(this.app)) {
            hnp.d(this.TAG, "privacy unavailable, skip AI init");
            return;
        }
        hnp.d(this.TAG, "initAIUnit create matting clients");
        this.mMattingClient = new n1(this.app, this.TAG);
        WallPaperMattingClient wallPaperMattingClient = new WallPaperMattingClient(this.app);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(wallPaperMattingClient.init());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g(this.TAG, "wallpaper matting init fail: " + thM4892exceptionOrNullimpl.getMessage());
        }
        this.mWallpaperMattingClient = wallPaperMattingClient;
    }

    public final void M() {
        synchronized (this.fgOpaqueRegionLock) {
            this.fgOpaqueRegionCache = null;
            this.fgOpaqueRegionCacheBitmap = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Bitmap N(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return in1.r(bitmap);
    }

    public final Object O(n1 n1Var, ImageMattingRequest imageMattingRequest, String str, Continuation<? super ImageMattingResultRspData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        n1Var.r(imageMattingRequest, new e(cancellableContinuationImpl, this));
        cancellableContinuationImpl.invokeOnCancellation(new f(n1Var, str));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final CloudMattingSource P(String sourceUri, Bitmap origin) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Object objM4889constructorimpl3;
        Object obj = null;
        if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
            sourceUri = null;
        }
        if (sourceUri != null) {
            if (StringsKt.startsWith$default(sourceUri, "content://", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(Uri.parse(sourceUri));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                    objM4889constructorimpl2 = null;
                }
                Uri uri = (Uri) objM4889constructorimpl2;
                if (uri != null) {
                    return new CloudMattingSource(uri, null);
                }
            } else {
                File file = new File(sourceUri);
                if (file.exists()) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM4889constructorimpl3 = Result.m4889constructorimpl(FileProvider.getUriForFile(this.app, "com.heytap.health.watchfacefileprovider", file));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
                        objM4889constructorimpl3 = null;
                    }
                    Uri uri2 = (Uri) objM4889constructorimpl3;
                    if (uri2 != null) {
                        return new CloudMattingSource(uri2, null);
                    }
                }
            }
        }
        File file2 = new File(this.app.getCacheDir(), "matting_src_" + System.currentTimeMillis() + ".png");
        try {
            Result.Companion companion5 = Result.INSTANCE;
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                origin.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                Uri uriForFile = FileProvider.getUriForFile(this.app, "com.heytap.health.watchfacefileprovider", file2);
                Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
                objM4889constructorimpl = Result.m4889constructorimpl(new CloudMattingSource(uriForFile, file2));
            } finally {
            }
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            hnp.g(this.TAG, "resolveCloudMattingSourceUri fallback persist failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (CloudMattingSource) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File Q(String outputDirPath) {
        File cacheDir;
        if (outputDirPath == null) {
            cacheDir = this.app.getCacheDir();
        } else {
            if (StringsKt.isBlank(outputDirPath)) {
                outputDirPath = null;
            }
            if (outputDirPath != null) {
                cacheDir = new File(outputDirPath);
            }
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        Intrinsics.checkNotNull(cacheDir);
        return cacheDir;
    }

    public final void R(List<? extends Uri> uris) {
        Object objM4889constructorimpl;
        for (Uri uri : uris) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.app.revokeUriPermission(uri, 1);
                this.app.revokeUriPermission(uri, 2);
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g(this.TAG, "revokeUriPermission failed: " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(Bitmap bitmap, String str, String str2, Continuation<? super String> continuation) throws Throwable {
        ImgTempEditViewModel$runCloudContourMask$1 imgTempEditViewModel$runCloudContourMask$1;
        List<File> listE;
        Collection arrayList;
        String str3;
        Object objM4889constructorimpl;
        CloudMattingSource cloudMattingSource;
        Uri uri;
        String str4;
        List<File> list;
        Collection collection;
        String strV;
        Bitmap bitmap2 = bitmap;
        if (continuation instanceof ImgTempEditViewModel$runCloudContourMask$1) {
            imgTempEditViewModel$runCloudContourMask$1 = (ImgTempEditViewModel$runCloudContourMask$1) continuation;
            int i = imgTempEditViewModel$runCloudContourMask$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imgTempEditViewModel$runCloudContourMask$1.label = i - Integer.MIN_VALUE;
            } else {
                imgTempEditViewModel$runCloudContourMask$1 = new ImgTempEditViewModel$runCloudContourMask$1(this, continuation);
            }
        }
        Object objO = imgTempEditViewModel$runCloudContourMask$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imgTempEditViewModel$runCloudContourMask$1.label;
        String str5 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objO);
            n1 n1Var = this.mMattingClient;
            if (n1Var == null) {
                hnp.g(this.TAG, "runCloudContourMask client null");
                return null;
            }
            CloudMattingSource cloudMattingSourceP = P(str, bitmap2);
            if (cloudMattingSourceP == null) {
                hnp.g(this.TAG, "runCloudContourMask resolve source uri failed");
                return null;
            }
            Uri uri2 = cloudMattingSourceP.getUri();
            File cacheDir = this.app.getCacheDir();
            Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
            listE = E(cacheDir, 6);
            List<File> list2 = listE;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(FileProvider.getUriForFile(this.app, "com.heytap.health.watchfacefileprovider", (File) it.next()));
                str5 = str5;
            }
            str3 = str5;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.app.grantUriPermission("com.oplus.aiunit", uri2, 1);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    cloudMattingSource = cloudMattingSourceP;
                    uri = uri2;
                    list = listE;
                    collection = arrayList;
                    R(CollectionsKt.plus((Collection) CollectionsKt.listOf(uri), (Iterable) collection));
                    F(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOfNotNull(cloudMattingSource.getTempFile())));
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g(this.TAG, "grant source read fail: " + thM4892exceptionOrNullimpl.getMessage());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.app.grantUriPermission("com.oplus.aiunit", (Uri) it2.next(), 2);
            }
            ImageMattingRequest imageMattingRequest = new ImageMattingRequest();
            imageMattingRequest.setImageUri(uri2.toString());
            imageMattingRequest.setImageBackUriList(CollectionsKt.emptyList());
            imageMattingRequest.setExtension(D());
            imageMattingRequest.setTimeout(30000);
            imageMattingRequest.setRequestId(string);
            imgTempEditViewModel$runCloudContourMask$1.L$0 = bitmap2;
            imgTempEditViewModel$runCloudContourMask$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            str4 = str2;
            imgTempEditViewModel$runCloudContourMask$1.L$2 = str4;
            imgTempEditViewModel$runCloudContourMask$1.L$3 = SpillingKt.nullOutSpilledVariable(n1Var);
            imgTempEditViewModel$runCloudContourMask$1.L$4 = cloudMattingSourceP;
            imgTempEditViewModel$runCloudContourMask$1.L$5 = uri2;
            imgTempEditViewModel$runCloudContourMask$1.L$6 = listE;
            imgTempEditViewModel$runCloudContourMask$1.L$7 = arrayList;
            imgTempEditViewModel$runCloudContourMask$1.L$8 = SpillingKt.nullOutSpilledVariable(string);
            imgTempEditViewModel$runCloudContourMask$1.L$9 = SpillingKt.nullOutSpilledVariable(imageMattingRequest);
            imgTempEditViewModel$runCloudContourMask$1.label = 1;
            objO = O(n1Var, imageMattingRequest, string, imgTempEditViewModel$runCloudContourMask$1);
            if (objO == coroutine_suspended) {
                return coroutine_suspended;
            }
            cloudMattingSource = cloudMattingSourceP;
            uri = uri2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (List) imgTempEditViewModel$runCloudContourMask$1.L$7;
            list = (List) imgTempEditViewModel$runCloudContourMask$1.L$6;
            uri = (Uri) imgTempEditViewModel$runCloudContourMask$1.L$5;
            cloudMattingSource = (CloudMattingSource) imgTempEditViewModel$runCloudContourMask$1.L$4;
            String str6 = (String) imgTempEditViewModel$runCloudContourMask$1.L$2;
            Bitmap bitmap3 = (Bitmap) imgTempEditViewModel$runCloudContourMask$1.L$0;
            try {
                ResultKt.throwOnFailure(objO);
                arrayList = collection;
                listE = list;
                bitmap2 = bitmap3;
                str4 = str6;
                str3 = null;
            } catch (Throwable th3) {
                th = th3;
                R(CollectionsKt.plus((Collection) CollectionsKt.listOf(uri), (Iterable) collection));
                F(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOfNotNull(cloudMattingSource.getTempFile())));
                throw th;
            }
        }
        try {
            ImageMattingResultRspData imageMattingResultRspData = (ImageMattingResultRspData) objO;
            if (imageMattingResultRspData != null) {
                List<ImageMattingResultData> imageMattingResult = imageMattingResultRspData.getImageMattingResult();
                Intrinsics.checkNotNullExpressionValue(imageMattingResult, "getImageMattingResult(...)");
                ImageMattingResultData imageMattingResultData = (ImageMattingResultData) CollectionsKt.firstOrNull((List) imageMattingResult);
                if (imageMattingResultData != null) {
                    PointF[] pointFArrZ = Z(imageMattingResultData.getStrokeCoordinates(), bitmap2);
                    if (pointFArrZ != null) {
                        hnp.d(this.TAG, "runCloudContourMask contourPoints=" + pointFArrZ.length);
                        strV = V(pointFArrZ, str4);
                    } else {
                        strV = str3;
                    }
                    R(CollectionsKt.plus((Collection) CollectionsKt.listOf(uri), (Iterable) arrayList));
                    F(CollectionsKt.plus((Collection) listE, (Iterable) CollectionsKt.listOfNotNull(cloudMattingSource.getTempFile())));
                    return strV;
                }
                hnp.g(this.TAG, "runCloudContourMask no subject");
            }
            R(CollectionsKt.plus((Collection) CollectionsKt.listOf(uri), (Iterable) arrayList));
            F(CollectionsKt.plus((Collection) listE, (Iterable) CollectionsKt.listOfNotNull(cloudMattingSource.getTempFile())));
            return str3;
        } catch (Throwable th4) {
            th = th4;
            list = listE;
            collection = arrayList;
            R(CollectionsKt.plus((Collection) CollectionsKt.listOf(uri), (Iterable) collection));
            F(CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.listOfNotNull(cloudMattingSource.getTempFile())));
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(Bitmap bitmap, String str, String str2, Continuation<? super MattingPersistResult> continuation) throws Throwable {
        ImgTempEditViewModel$runMattingDepthBitmap$1 imgTempEditViewModel$runMattingDepthBitmap$1;
        Bitmap bitmap2;
        String str3;
        if (continuation instanceof ImgTempEditViewModel$runMattingDepthBitmap$1) {
            imgTempEditViewModel$runMattingDepthBitmap$1 = (ImgTempEditViewModel$runMattingDepthBitmap$1) continuation;
            int i = imgTempEditViewModel$runMattingDepthBitmap$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imgTempEditViewModel$runMattingDepthBitmap$1.label = i - Integer.MIN_VALUE;
            } else {
                imgTempEditViewModel$runMattingDepthBitmap$1 = new ImgTempEditViewModel$runMattingDepthBitmap$1(this, continuation);
            }
        }
        Object obj = imgTempEditViewModel$runMattingDepthBitmap$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imgTempEditViewModel$runMattingDepthBitmap$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapU = U(bitmap);
            if (bitmapU == null) {
                hnp.g(this.TAG, "runMattingDepthBitmap wallpaper foreground null");
                return null;
            }
            String strW = W(bitmapU, str2);
            imgTempEditViewModel$runMattingDepthBitmap$1.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            imgTempEditViewModel$runMattingDepthBitmap$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            imgTempEditViewModel$runMattingDepthBitmap$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            imgTempEditViewModel$runMattingDepthBitmap$1.L$3 = bitmapU;
            imgTempEditViewModel$runMattingDepthBitmap$1.L$4 = strW;
            imgTempEditViewModel$runMattingDepthBitmap$1.label = 1;
            Object objS = S(bitmap, str, str2, imgTempEditViewModel$runMattingDepthBitmap$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            bitmap2 = bitmapU;
            obj = objS;
            str3 = strW;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) imgTempEditViewModel$runMattingDepthBitmap$1.L$4;
            bitmap2 = (Bitmap) imgTempEditViewModel$runMattingDepthBitmap$1.L$3;
            ResultKt.throwOnFailure(obj);
        }
        String str4 = (String) obj;
        hnp.d(this.TAG, "runMattingDepthBitmap persist resultPath=" + str3 + " maskPath=" + str4);
        return new MattingPersistResult(bitmap2, str3, str4);
    }

    public final Bitmap U(Bitmap origin) {
        Object objM4889constructorimpl;
        WallPaperMattingClient wallPaperMattingClient = this.mWallpaperMattingClient;
        Object obj = null;
        if (wallPaperMattingClient == null) {
            hnp.g(this.TAG, "runWallpaperMattingForeground client null");
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WallPaperMattingResult wallPaperMattingResultMatting = wallPaperMattingClient.matting(true, origin, 2.5f);
            Intrinsics.checkNotNullExpressionValue(wallPaperMattingResultMatting, "matting(...)");
            hnp.d(this.TAG, "runWallpaperMattingForeground code=" + wallPaperMattingResultMatting.getCode());
            objM4889constructorimpl = Result.m4889constructorimpl(wallPaperMattingResultMatting.getCode() == 0 ? N(wallPaperMattingResultMatting.getResultBitmap()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            hnp.g(this.TAG, "runWallpaperMattingForeground fail: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (Bitmap) obj;
    }

    public final String V(PointF[] points, String outputDirPath) {
        Object objM4889constructorimpl;
        Object obj = null;
        if (points.length == 0) {
            hnp.g(this.TAG, "saveMattingMaskTxt points empty");
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(Q(outputDirPath), "template_matting_mask.txt");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charsets.UTF_8), 8192);
            try {
                int length = points.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    PointF pointF = points[i];
                    int i3 = i2 + 1;
                    Writer writerAppend = bufferedWriter.append((CharSequence) String.valueOf(i2)).append((CharSequence) Consistents.CONTACT_DOS).append((CharSequence) String.valueOf(pointF.x)).append((CharSequence) Consistents.CONTACT_DOS).append((CharSequence) String.valueOf(pointF.y));
                    Intrinsics.checkNotNullExpressionValue(writerAppend, "append(...)");
                    writerAppend.append('\n');
                    i++;
                    i2 = i3;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                objM4889constructorimpl = Result.m4889constructorimpl(file.getAbsolutePath());
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            hnp.g(this.TAG, "saveMattingMaskTxt failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (String) obj;
    }

    public final String W(Bitmap bitmap, String outputDirPath) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(Q(outputDirPath), "template_matting_fg.png");
            in1.L(bitmap, file.getAbsolutePath());
            objM4889constructorimpl = Result.m4889constructorimpl(file.getAbsolutePath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g(this.TAG, "saveMattingResultBitmap failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }

    public final void X(Bitmap frame, String slotKey, String templateSaveDirPath) {
        Object objM4889constructorimpl;
        if (frame == null || templateSaveDirPath == null) {
            return;
        }
        if (StringsKt.isBlank(templateSaveDirPath)) {
            templateSaveDirPath = null;
        }
        if (templateSaveDirPath == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileOutputStream fileOutputStream = new FileOutputStream(new File(templateSaveDirPath, "video_first_frame_" + slotKey + ".png"));
            try {
                boolean zCompress = frame.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(zCompress));
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g(this.TAG, "saveVideoFirstFrameBitmap failed slot=" + slotKey + ": " + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    public final void Y(@NotNull String videoContentKey) {
        UIEditData uIEditDataB;
        UIEditData uIEditData;
        Intrinsics.checkNotNullParameter(videoContentKey, "videoContentKey");
        MutableStateFlow<UIEditData> mutableStateFlow = this._uiState;
        do {
            UIEditData value = mutableStateFlow.getValue();
            uIEditDataB = value;
            TemplateImageItem template = uIEditDataB.getTemplate();
            if (template == null) {
                uIEditData = value;
            } else {
                uIEditDataB = UIEditData.b(uIEditDataB, TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, videoContentKey, false, false, null, null, null, null, null, null, -1, -33554433, 3, null), null, false, false, false, null, 0, 0, null, null, null, null, null, false, false, false, null, 131070, null);
                uIEditData = value;
            }
        } while (!mutableStateFlow.compareAndSet(uIEditData, uIEditDataB));
    }

    public final PointF[] Z(List<? extends List<Integer>> strokeCoords, Bitmap origin) {
        List<? extends List<Integer>> list = strokeCoords;
        if (list != null && !list.isEmpty()) {
            float width = origin.getWidth();
            float height = origin.getHeight();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = strokeCoords.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                PointF pointF = list2.size() >= 2 ? new PointF((((Number) list2.get(0)).floatValue() / 10000.0f) * width, (((Number) list2.get(1)).floatValue() / 10000.0f) * height) : null;
                if (pointF != null) {
                    arrayList.add(pointF);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                return (PointF[]) arrayList.toArray(new PointF[0]);
            }
        }
        return null;
    }

    @NotNull
    public final VideoEditGateContext b0(@Nullable String saveDirPath, @Nullable String templateRootDirPath, @Nullable String fallbackBgShadeMaskPath, boolean isMultiTemplate) {
        return new VideoEditGateContext(saveDirPath, this.maskGateTemplate, this.maskGateFrame, templateRootDirPath, fallbackBgShadeMaskPath, isMultiTemplate);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Unit unit;
        Job job = this.strokeRequestJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        I().release();
        n1 n1Var = this.mMattingClient;
        if (n1Var != null) {
            n1Var.clear();
        }
        n1 n1Var2 = this.mMattingClient;
        if (n1Var2 != null) {
            n1Var2.destroy();
        }
        this.mMattingClient = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            WallPaperMattingClient wallPaperMattingClient = this.mWallpaperMattingClient;
            if (wallPaperMattingClient != null) {
                wallPaperMattingClient.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m4889constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        this.mWallpaperMattingClient = null;
        super.onCleared();
    }
}
