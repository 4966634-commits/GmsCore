package com.heytap.sports.home;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.home.compose.SportsHomeExerciseLoad;
import com.heytap.sports.home.compose.SportsHomeFatMaxUI;
import com.heytap.sports.home.util.RecordDataRepository;
import com.oplus.aiunit.vision.KeepHomeStatisticsBean;
import com.oplus.aiunit.vision.KeepTransSubList;
import com.oplus.aiunit.vision.RunningHighOrderBean;
import com.oplus.aiunit.vision.SportsHomeCalendarData;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f1l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.j98;
import com.oplus.aiunit.vision.o1l;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.seh;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ½\u00012\u00020\u0001:\u0002È\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020$0(¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0/0+¢\u0006\u0004\b0\u0010.J\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002010+¢\u0006\u0004\b2\u0010.J\r\u00103\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\u0003J\r\u00104\u001a\u00020\u0004¢\u0006\u0004\b4\u0010\u0003J\r\u00105\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0003J\r\u00106\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u0003J\r\u00107\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\u0003J\r\u00108\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u0003J\r\u00109\u001a\u00020\u0004¢\u0006\u0004\b9\u0010\u0003J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\u0004H\u0014¢\u0006\u0004\b;\u0010\u0003R\u0014\u0010?\u001a\u00020<8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010*R\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010*R)\u0010Y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bW\u0010P\u001a\u0004\bX\u0010*R)\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010*R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\b]\u0010P\u001a\u0004\b^\u0010*R)\u0010b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\b`\u0010P\u001a\u0004\ba\u0010*R)\u0010e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bc\u0010P\u001a\u0004\bd\u0010*R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\bf\u0010P\u001a\u0004\bg\u0010*R)\u0010k\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bi\u0010P\u001a\u0004\bj\u0010*R)\u0010n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bl\u0010P\u001a\u0004\bm\u0010*R\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\bo\u0010P\u001a\u0004\bp\u0010*R)\u0010s\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\b\u000b\u0010P\u001a\u0004\br\u0010*R)\u0010u\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\b\u0005\u0010P\u001a\u0004\bt\u0010*R\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\b\n\u0010P\u001a\u0004\bv\u0010*R)\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\b\f\u0010P\u001a\u0004\bx\u0010*R)\u0010|\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\f\n\u0004\bz\u0010P\u001a\u0004\b{\u0010*R\u001d\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\f\n\u0004\b}\u0010P\u001a\u0004\b~\u0010*R,\u0010\u0082\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010P\u001a\u0005\b\u0081\u0001\u0010*R,\u0010\u0085\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010P\u001a\u0005\b\u0084\u0001\u0010*R\u001f\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\r\n\u0004\b\u0016\u0010P\u001a\u0005\b\u0086\u0001\u0010*R+\u0010\u0089\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\r\n\u0004\b2\u0010P\u001a\u0005\b\u0088\u0001\u0010*R,\u0010\u008c\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010P\u001a\u0005\b\u008b\u0001\u0010*R \u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010P\u001a\u0005\b\u008e\u0001\u0010*R,\u0010\u0092\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010P\u001a\u0005\b\u0091\u0001\u0010*R,\u0010\u0094\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010P\u001a\u0005\b\u0093\u0001\u0010*R \u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010P\u001a\u0005\b\u0095\u0001\u0010*R+\u0010\u0098\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\r\n\u0004\bQ\u0010P\u001a\u0005\b\u0097\u0001\u0010*R+\u0010\u009a\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0(8\u0006¢\u0006\r\n\u0004\b^\u0010P\u001a\u0005\b\u0099\u0001\u0010*R\u001f\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020N0(8\u0006¢\u0006\r\n\u0004\b-\u0010P\u001a\u0005\b\u009b\u0001\u0010*R\u001b\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020$0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010PR\"\u0010\u009f\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009e\u00010/0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR \u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00140(8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010P\u001a\u0005\b\u0090\u0001\u0010*R \u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140(8\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010P\u001a\u0005\b¡\u0001\u0010*R \u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110(8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010P\u001a\u0005\b£\u0001\u0010*R#\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110¥\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010¦\u0001\u001a\u0006\b\u008d\u0001\u0010§\u0001R7\u0010©\u0001\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0V0/0/0(8\u0006¢\u0006\r\n\u0005\b\u0099\u0001\u0010P\u001a\u0004\b}\u0010*R \u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010(8\u0006¢\u0006\r\n\u0005\b\u008b\u0001\u0010P\u001a\u0004\bz\u0010*R \u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010(8\u0006¢\u0006\r\n\u0004\bm\u0010P\u001a\u0005\b\u008a\u0001\u0010*R'\u0010°\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030®\u00010/0(8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010P\u001a\u0005\b¯\u0001\u0010*R\u001d\u0010±\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010PR\u001e\u0010³\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010²\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010PR!\u0010´\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0/0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010PR\u001b\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u0002010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010PR\u0018\u0010·\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010¶\u0001R$\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010¸\u00018\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010º\u0001\u001a\u0006\b\u0080\u0001\u0010»\u0001R!\u0010¾\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110(8\u0006¢\u0006\r\n\u0004\bX\u0010P\u001a\u0005\b½\u0001\u0010*R\u001b\u0010Á\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010À\u0001R#\u0010Ã\u0001\u001a\n\u0012\u0005\u0012\u00030Â\u00010¸\u00018\u0006¢\u0006\u000f\n\u0005\bx\u0010º\u0001\u001a\u0006\b\u0083\u0001\u0010»\u0001R\u001b\u0010Ä\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\br\u0010À\u0001R\u0017\u0010Ç\u0001\u001a\u00030Å\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010Æ\u0001¨\u0006É\u0001"}, d2 = {"Lcom/heytap/sports/home/SportsHomeViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "N0", "C0", "D0", "L0", "B", "z", "C", "R0", "F0", "E0", "M0", "", "Q0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "time", "H", "(J)J", "Ljava/time/LocalDate;", "N", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", UserInfo.SEX_OTHER, "(J)Ljava/time/LocalDateTime;", "date", "e0", "(Ljava/time/LocalDate;)J", "O0", "A0", "()Z", "", "sportMode", "P0", "(I)V", "Landroidx/lifecycle/MutableLiveData;", "x0", "()Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Z", "()Landroidx/lifecycle/LiveData;", "", "S", "Lcom/oplus/aiunit/vision/ach;", "I", "S0", "B0", "G0", "J0", "I0", "H0", "T0", "K0", "onCleared", "", "j", "Ljava/lang/String;", "SP_NAME", "k", "SP_TAB_HAS_CLICKED", "Lcom/heytap/sports/home/SportsHomeRepository;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/sports/home/SportsHomeRepository;", "repository", "Lcom/heytap/sports/home/util/RecordDataRepository;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/home/util/RecordDataRepository;", "trackBitmapRepository", "Lcom/oplus/aiunit/vision/f1l;", "n", "Lcom/oplus/aiunit/vision/f1l;", "keepRepository", "Lcom/oplus/aiunit/vision/n1l;", "o", "Landroidx/lifecycle/MutableLiveData;", "X", "oRecords", TtmlNode.TAG_P, "c0", "oWalkRecords", "Lkotlin/Pair;", "q", "t0", "totalRopeSkippingStat", "r", "n0", "totalMonthRopeSkippingStat", CmcdData.STREAMING_FORMAT_SS, "Y", "oRopeSkippingRecords", "t", "u0", "totalSwimmingStat", "u", "o0", "totalMonthSwimmingStat", "v", "a0", "oSwimmingRecords", "w", "r0", "totalMountainClimbingStat", "x", "l0", "totalMonthMountainClimbingStat", "y", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "oMountainClimbingRecords", "w0", "totalYogaStat", "q0", "totalMonthYogaStat", "d0", "oYogaRecords", "v0", "totalTennisStat", "D", "p0", "totalMonthTennisStat", ExifInterface.LONGITUDE_EAST, "b0", "oTennisRecords", UserInfo.SEX_FEMALE, "f0", "totalBasketBallStat", "G", "i0", "totalMonthBasketBallStat", "R", "oBasketBallRecords", "h0", "totalFootballStat", "L", "k0", "totalMonthFootballStat", "M", "U", "oFootballRecords", "Q", "s0", "totalPingPongStat", "m0", "totalMonthPingPongStat", ExifInterface.LONGITUDE_WEST, "oPingPongRecords", "g0", "totalFitnessStat", "j0", "totalMonthFitnessStat", ExifInterface.GPS_DIRECTION_TRUE, "oFitnessRecords", "mSportMode", "Lcom/heytap/health/operations/bean/MedalListBean;", "mMedalListBean", "mWalkTotalMiles", "P", "mRunTotalMiles", "z0", "isMetricUnitUnit", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/base/livedata/OLiveData;", "()Lcom/heytap/health/base/livedata/OLiveData;", "keepTabSwitch", "currentMonthStatistics", "Lcom/oplus/aiunit/vision/kzk;", "currentMonthCalendar", "Lcom/oplus/aiunit/vision/hka;", "keepStatistics", "Lcom/oplus/aiunit/vision/lka;", "K", "keepListLiveData", "oRunRecord", "Landroid/graphics/Bitmap;", "oRunRecordTrickBitmap", "bestRecords", "oHighOrder", "J", "keepListUpdateTime", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/home/compose/SportsHomeExerciseLoad;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/runtime/MutableState;", "exerciseLoadCardState", "y0", "isExerciseShowed", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "exerciseLoadQueryJob", "Lcom/heytap/sports/home/compose/SportsHomeFatMaxUI;", "fatMax", "fatMaxQueryJob", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "scopeExceptionHandler", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n46#2,4:717\n13472#3,2:721\n13472#3:723\n13473#3:725\n1#4:724\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel\n*L\n172#1:717,4\n223#1:721,2\n246#1:723\n246#1:725\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel extends BaseViewModel {
    public static final int z0 = 8;

    /* renamed from: u0, reason: from kotlin metadata */
    @Nullable
    public Job exerciseLoadQueryJob;

    /* renamed from: w0, reason: from kotlin metadata */
    @Nullable
    public Job fatMaxQueryJob;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String SP_NAME = "health_common_sp_name";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String SP_TAB_HAS_CLICKED = "key_sports_tab_clicked_red_dot";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final SportsHomeRepository repository = new SportsHomeRepository();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final RecordDataRepository trackBitmapRepository = new RecordDataRepository();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final f1l keepRepository = new f1l();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oRecords = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oWalkRecords = new MutableLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalRopeSkippingStat = new MutableLiveData<>();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthRopeSkippingStat = new MutableLiveData<>();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oRopeSkippingRecords = new MutableLiveData<>();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalSwimmingStat = new MutableLiveData<>();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthSwimmingStat = new MutableLiveData<>();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oSwimmingRecords = new MutableLiveData<>();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMountainClimbingStat = new MutableLiveData<>();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthMountainClimbingStat = new MutableLiveData<>();

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oMountainClimbingRecords = new MutableLiveData<>();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalYogaStat = new MutableLiveData<>();

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthYogaStat = new MutableLiveData<>();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oYogaRecords = new MutableLiveData<>();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalTennisStat = new MutableLiveData<>();

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthTennisStat = new MutableLiveData<>();

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oTennisRecords = new MutableLiveData<>();

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalBasketBallStat = new MutableLiveData<>();

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthBasketBallStat = new MutableLiveData<>();

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oBasketBallRecords = new MutableLiveData<>();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalFootballStat = new MutableLiveData<>();

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthFootballStat = new MutableLiveData<>();

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oFootballRecords = new MutableLiveData<>();

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalPingPongStat = new MutableLiveData<>();

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthPingPongStat = new MutableLiveData<>();

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oPingPongRecords = new MutableLiveData<>();

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalFitnessStat = new MutableLiveData<>();

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> totalMonthFitnessStat = new MutableLiveData<>();

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeRecordData> oFitnessRecords = new MutableLiveData<>();

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> mSportMode = new MutableLiveData<>();

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<MedalListBean>> mMedalListBean = new MutableLiveData<>();

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Long> mWalkTotalMiles = new MutableLiveData<>();

    /* renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Long> mRunTotalMiles = new MutableLiveData<>();

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> isMetricUnitUnit = new MutableLiveData<>();

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Boolean> keepTabSwitch = new OLiveData<>();

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<List<Pair<Integer, Integer>>>> currentMonthStatistics = new MutableLiveData<>();

    /* renamed from: k0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportsHomeCalendarData> currentMonthCalendar = new MutableLiveData<>();

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<KeepHomeStatisticsBean> keepStatistics = new MutableLiveData<>();

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<KeepTransSubList>> keepListLiveData = new MutableLiveData<>();

    /* renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<TrackMetadataStat> oRunRecord = new MutableLiveData<>();

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Bitmap> oRunRecordTrickBitmap = new MutableLiveData<>();

    /* renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<TrackMetadataStat>> bestRecords = new MutableLiveData<>();

    /* renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<RunningHighOrderBean> oHighOrder = new MutableLiveData<>();

    /* renamed from: r0, reason: collision with root package name and from kotlin metadata */
    public long keepListUpdateTime = -1;

    /* renamed from: s0, reason: from kotlin metadata */
    @NotNull
    public final MutableState<SportsHomeExerciseLoad> exerciseLoadCardState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SportsHomeExerciseLoad(0, null, null, 7, null), null, 2, null);

    /* renamed from: t0, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> isExerciseShowed = new MutableLiveData<>();

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final MutableState<SportsHomeFatMaxUI> fatMax = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SportsHomeFatMaxUI.INSTANCE.a(), null, 2, null);

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler scopeExceptionHandler = new h(CoroutineExceptionHandler.INSTANCE);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T1, T2, T3, T4, T5, R> implements j98 {
        public static final b<T1, T2, T3, T4, T5, R> a = new b<>();

        @Override // com.oplus.aiunit.vision.j98
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RunningHighOrderBean a(List<MetadataUnit> o1, List<MetadataUnit> o2, List<MetadataUnit> o3, List<MetadataUnit> o4, List<MetadataUnit> o5) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            Intrinsics.checkNotNullParameter(o3, "o3");
            Intrinsics.checkNotNullParameter(o4, "o4");
            Intrinsics.checkNotNullParameter(o5, "o5");
            RunningHighOrderBean runningHighOrderBean = new RunningHighOrderBean(null, null, null, null, null, 31, null);
            runningHighOrderBean.f(o1);
            runningHighOrderBean.j(o2);
            runningHighOrderBean.g(o3);
            runningHighOrderBean.h(o4);
            runningHighOrderBean.i(o5);
            return runningHighOrderBean;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(RunningHighOrderBean value) {
            Intrinsics.checkNotNullParameter(value, "value");
            SportsHomeViewModel.this.oHighOrder.postValue(value);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends TrackMetadataStat> dataList) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            SportsHomeViewModel.this.X().postValue(new SportsHomeRecordData(0L, dataList, 1, null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$findWalkRecords$disposable$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,716:1\n1563#2:717\n1634#2,3:718\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$findWalkRecords$disposable$1\n*L\n414#1:717\n414#1:718,3\n*E\n"})
    public static final class e<T> implements a04 {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$findWalkRecords$disposable$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,716:1\n11228#2:717\n11563#2,3:718\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$findWalkRecords$disposable$1$1\n*L\n416#1:717\n416#1:718,3\n*E\n"})
        public static final class a<T, R> implements g98 {
            public static final a<T, R> i = new a<>();

            @Override // com.oplus.aiunit.vision.g98
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<TrackMetadataStat> apply(Object[] dataList1) {
                Intrinsics.checkNotNullParameter(dataList1, "dataList1");
                ArrayList arrayList = new ArrayList(dataList1.length);
                for (Object obj : dataList1) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.databaseengine.model.TrackMetadataStat");
                    arrayList.add((TrackMetadataStat) obj);
                }
                return arrayList;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b<T> implements a04 {
            public final /* synthetic */ SportsHomeViewModel i;

            public b(SportsHomeViewModel sportsHomeViewModel) {
                this.i = sportsHomeViewModel;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(List<? extends TrackMetadataStat> value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.i.c0().postValue(new SportsHomeRecordData(0L, value, 1, null));
            }
        }

        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends TrackMetadataStat> dataList) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            if (dataList.isEmpty()) {
                SportsHomeViewModel.this.c0().postValue(new SportsHomeRecordData(0L, new ArrayList(), 1, null));
                return;
            }
            List<? extends TrackMetadataStat> list = dataList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ocd.d0((TrackMetadataStat) it.next()));
            }
            ocd.c1(arrayList, a.i).E(new b(SportsHomeViewModel.this)).c();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryKeep$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,716:1\n827#2:717\n855#2,2:718\n*S KotlinDebug\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryKeep$1\n*L\n338#1:717\n338#1:718,2\n*E\n"})
    public static final class f<T> implements a04 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(NetResult<List<KeepTransSubList>> it) {
            List<KeepTransSubList> list;
            Intrinsics.checkNotNullParameter(it, "it");
            if (!it.isSucceed() || (list = it.body) == null) {
                SportsHomeViewModel.this.K().postValue(CollectionsKt.emptyList());
                return;
            }
            f2b.o("SportsHomeViewModel", "queryKeep() " + list.size());
            MutableLiveData<List<KeepTransSubList>> mutableLiveDataK = SportsHomeViewModel.this.K();
            List<KeepTransSubList> body = it.body;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            ArrayList arrayList = new ArrayList();
            for (T t : body) {
                KeepTransSubList keepTransSubList = (KeepTransSubList) t;
                if (keepTransSubList.getTarget() != 4 && keepTransSubList.getTarget() != 5 && keepTransSubList.getTarget() != 6) {
                    arrayList.add(t);
                }
            }
            mutableLiveDataK.postValue(arrayList);
            SportsHomeViewModel.this.keepListUpdateTime = System.currentTimeMillis();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ Pair<Integer, MutableLiveData<Long>> i;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Pair<Integer, ? extends MutableLiveData<Long>> pair) {
            this.i = pair;
        }

        public final void a(long j) {
            this.i.getSecond().postValue(Long.valueOf(j));
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).longValue());
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel\n*L\n1#1,48:1\n173#2,2:49\n*E\n"})
    public static final class h extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public h(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("SportsHomeViewModel", "scope exception: " + exception.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T1, T2, T3, R> implements h98 {
        public static final i<T1, T2, T3, R> a = new i<>();

        @Override // com.oplus.aiunit.vision.h98
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ArrayList<TrackMetadataStat> a(TrackMetadataStat distance, TrackMetadataStat duration, TrackMetadataStat pace) {
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(pace, "pace");
            return CollectionsKt.arrayListOf(distance, pace, duration);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public j() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ArrayList<TrackMetadataStat> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            SportsHomeViewModel.this.bestRecords.postValue(value);
        }
    }

    public final void A() {
        io.reactivex.rxjava3.disposables.a aVarD = this.repository.a().m(seh.c()).d(new d());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    public final boolean A0() {
        return hnh.m(this.SP_NAME).h(this.SP_TAB_HAS_CLICKED, false);
    }

    public final void B() {
        n(this.repository.c().m(seh.c()).d(new a04() { // from class: com.heytap.sports.home.SportsHomeViewModel$findRunningRecord$1
            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(List<? extends TrackMetadataStat> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list);
                SportsHomeViewModel sportsHomeViewModel = this.i;
                TrackMetadataStat trackMetadataStat = (TrackMetadataStat) objFirstOrNull;
                sportsHomeViewModel.oRunRecord.postValue(trackMetadataStat);
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(sportsHomeViewModel), null, null, new SportsHomeViewModel$findRunningRecord$1$1$1(sportsHomeViewModel, trackMetadataStat, null), 3, null);
            }
        }));
    }

    public final void B0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$keepTabSwitch$1(this, null), 2, null);
    }

    public final void C() {
        io.reactivex.rxjava3.disposables.a aVarD = this.repository.d().m(seh.c()).d(new e());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    public final void C0() {
        Pair[] pairArr = {TuplesKt.to(908, this.oRopeSkippingRecords), TuplesKt.to(104, this.oSwimmingRecords), TuplesKt.to(36, this.oMountainClimbingRecords), TuplesKt.to(107, this.oYogaRecords), TuplesKt.to(610, this.oTennisRecords), TuplesKt.to(604, this.oBasketBallRecords), TuplesKt.to(611, this.oFootballRecords), TuplesKt.to(608, this.oPingPongRecords), TuplesKt.to(103, this.oFitnessRecords)};
        for (int i2 = 0; i2 < 9; i2++) {
            Pair pair = pairArr[i2];
            final int iIntValue = ((Number) pair.component1()).intValue();
            final MutableLiveData mutableLiveData = (MutableLiveData) pair.component2();
            n(this.repository.g(iIntValue).m(seh.c()).d(new a04() { // from class: com.heytap.sports.home.SportsHomeViewModel$queryCommonSport$1$1

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryCommonSport$1$1$1", f = "SportsHomeViewModel.kt", i = {0, 0, 0, 0}, l = {256}, m = "invokeSuspend", n = {"bitmaps", "id", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "$i$a$-let-SportsHomeViewModel$queryCommonSport$1$1$1$1"}, s = {"L$0", "L$1", "I$0", "I$2"})
                @SourceDebugExtension({"SMAP\nSportsHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeViewModel.kt\ncom/heytap/sports/home/SportsHomeViewModel$queryCommonSport$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,716:1\n1#2:717\n*E\n"})
                /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryCommonSport$1$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ List<TrackMetadataStat> $dataList;
                    int I$0;
                    int I$1;
                    int I$2;
                    Object L$0;
                    Object L$1;
                    int label;
                    final /* synthetic */ SportsHomeViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public AnonymousClass1(List<? extends TrackMetadataStat> list, SportsHomeViewModel sportsHomeViewModel, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$dataList = list;
                        this.this$0 = sportsHomeViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$dataList, this.this$0, continuation);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0044 -> B:18:0x0072). Please report as a decompilation issue!!! */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0068 -> B:15:0x006b). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) {
                        int size;
                        Map map;
                        int i;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = this.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = this.$dataList.size();
                            map = linkedHashMap;
                            i = 0;
                            if (i >= size) {
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            size = this.I$1;
                            i = this.I$0;
                            String clientDataId = (String) this.L$1;
                            map = (Map) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            Bitmap bitmap = (Bitmap) obj;
                            if (bitmap != null) {
                                map.put(clientDataId, bitmap);
                            }
                            i++;
                            if (i >= size) {
                                return Unit.INSTANCE;
                            }
                            clientDataId = this.$dataList.get(i).getClientDataId();
                            if (clientDataId != null) {
                                SportsHomeViewModel sportsHomeViewModel = this.this$0;
                                List<TrackMetadataStat> list = this.$dataList;
                                RecordDataRepository recordDataRepository = sportsHomeViewModel.trackBitmapRepository;
                                boolean zB = o1l.b(list.get(i));
                                this.L$0 = map;
                                this.L$1 = clientDataId;
                                this.I$0 = i;
                                this.I$1 = size;
                                this.I$2 = 0;
                                this.label = 1;
                                obj = recordDataRepository.a(clientDataId, zB, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Bitmap bitmap2 = (Bitmap) obj;
                                if (bitmap2 != null) {
                                }
                            }
                            i++;
                            if (i >= size) {
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(List<? extends TrackMetadataStat> dataList) {
                    Intrinsics.checkNotNullParameter(dataList, "dataList");
                    mutableLiveData.postValue(new SportsHomeRecordData(0L, dataList, 1, null));
                    if (iIntValue == 102) {
                        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(dataList, this, null), 3, null);
                    }
                }
            }));
        }
    }

    @NotNull
    public final MutableLiveData<SportsHomeCalendarData> D() {
        return this.currentMonthCalendar;
    }

    public final void D0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryCommonSportTotalStat$1(this, null), 2, null);
    }

    @NotNull
    public final MutableLiveData<List<List<Pair<Integer, Integer>>>> E() {
        return this.currentMonthStatistics;
    }

    public final void E0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryCurrentMonthCalendar$1(this, null), 2, null);
    }

    @NotNull
    public final MutableState<SportsHomeExerciseLoad> F() {
        return this.exerciseLoadCardState;
    }

    public final void F0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryCurrentMonthStat$1(this, null), 2, null);
    }

    @NotNull
    public final MutableState<SportsHomeFatMaxUI> G() {
        return this.fatMax;
    }

    public final void G0() {
        A();
        F0();
        E0();
        J0();
        K0();
    }

    public final long H(long time) {
        LocalDate localDateWith = N(time).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return e0(localDateWith);
    }

    public final void H0() {
        N0();
        B();
        C();
        R0();
        z();
        C0();
        D0();
    }

    @NotNull
    public final LiveData<RunningHighOrderBean> I() {
        return this.oHighOrder;
    }

    public final void I0() {
        M0();
        L0();
    }

    public final void J0() {
        Job job = this.exerciseLoadQueryJob;
        if (job != null) {
            if (!job.isActive()) {
                job = null;
            }
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        this.exerciseLoadQueryJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryExerciseLoadData$2(this, null), 2, null);
    }

    @NotNull
    public final MutableLiveData<List<KeepTransSubList>> K() {
        return this.keepListLiveData;
    }

    public final void K0() {
        Job job = this.fatMaxQueryJob;
        if (job != null) {
            if (!job.isActive()) {
                job = null;
            }
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        this.fatMaxQueryJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryFatMaxData$2(this, null), 2, null);
    }

    @NotNull
    public final MutableLiveData<KeepHomeStatisticsBean> L() {
        return this.keepStatistics;
    }

    public final void L0() {
        f2b.o("SportsHomeViewModel", "queryKeep:updateTime:" + this.keepListUpdateTime);
        List<KeepTransSubList> value = this.keepListLiveData.getValue();
        if ((value == null || !value.isEmpty()) && System.currentTimeMillis() - this.keepListUpdateTime < 86400000) {
            return;
        }
        n(this.keepRepository.a().d(new f()));
    }

    @NotNull
    public final OLiveData<Boolean> M() {
        return this.keepTabSwitch;
    }

    public final void M0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SportsHomeVM").plus(this.scopeExceptionHandler), null, new SportsHomeViewModel$queryKeepStat$1(this, null), 2, null);
    }

    public final LocalDate N(long time) {
        LocalDate localDate = O(time).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    public final void N0() {
        Pair[] pairArr = {TuplesKt.to(100, this.mRunTotalMiles), TuplesKt.to(101, this.mWalkTotalMiles)};
        for (int i2 = 0; i2 < 2; i2++) {
            Pair pair = pairArr[i2];
            n(this.repository.f(((Number) pair.getFirst()).intValue()).m(seh.c()).d(new g(pair)));
        }
    }

    public final LocalDateTime O(long time) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    public final void O0() {
        hnh.m(this.SP_NAME).D(this.SP_TAB_HAS_CLICKED, true);
    }

    @NotNull
    public final MutableLiveData<Long> P() {
        return this.mRunTotalMiles;
    }

    public final void P0(int sportMode) {
        this.mSportMode.postValue(Integer.valueOf(sportMode));
    }

    @NotNull
    public final MutableLiveData<Long> Q() {
        return this.mWalkTotalMiles;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Q0(Continuation<? super Boolean> continuation) {
        SportsHomeViewModel$showExerciseLoadDebugData$1 sportsHomeViewModel$showExerciseLoadDebugData$1;
        if (continuation instanceof SportsHomeViewModel$showExerciseLoadDebugData$1) {
            sportsHomeViewModel$showExerciseLoadDebugData$1 = (SportsHomeViewModel$showExerciseLoadDebugData$1) continuation;
            int i2 = sportsHomeViewModel$showExerciseLoadDebugData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportsHomeViewModel$showExerciseLoadDebugData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportsHomeViewModel$showExerciseLoadDebugData$1 = new SportsHomeViewModel$showExerciseLoadDebugData$1(this, continuation);
            }
        }
        Object obj = sportsHomeViewModel$showExerciseLoadDebugData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportsHomeViewModel$showExerciseLoadDebugData$1.label;
        boolean z = true;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen")) {
                String strT = hnh.m("sport_debug_mode_sp").t("sport_debug_data_exercise_load");
                f2b.o("SportsHomeViewModel", "ExerciseLoadDebugData:" + strT);
                SportsHomeExerciseLoad sportsHomeExerciseLoad = (SportsHomeExerciseLoad) GsonUtil.a(strT, SportsHomeExerciseLoad.class);
                if (sportsHomeExerciseLoad == null) {
                    sportsHomeExerciseLoad = new SportsHomeExerciseLoad(0, null, null, 7, null);
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                SportsHomeViewModel$showExerciseLoadDebugData$2 sportsHomeViewModel$showExerciseLoadDebugData$2 = new SportsHomeViewModel$showExerciseLoadDebugData$2(this, sportsHomeExerciseLoad, null);
                sportsHomeViewModel$showExerciseLoadDebugData$1.L$0 = SpillingKt.nullOutSpilledVariable(sportsHomeExerciseLoad);
                sportsHomeViewModel$showExerciseLoadDebugData$1.label = 1;
                if (BuildersKt.withContext(main, sportsHomeViewModel$showExerciseLoadDebugData$2, sportsHomeViewModel$showExerciseLoadDebugData$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                z = false;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> R() {
        return this.oBasketBallRecords;
    }

    public final void R0() {
        io.reactivex.rxjava3.disposables.a aVarD = ocd.X0(this.repository.e("longest_distance"), this.repository.e("max_duration"), this.repository.e("fastest_avg_pace"), i.a).m(seh.c()).d(new j());
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }

    @NotNull
    public final LiveData<List<TrackMetadataStat>> S() {
        return this.bestRecords;
    }

    public final void S0() {
        this.mMedalListBean.postValue(rfa.a().u());
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> T() {
        return this.oFitnessRecords;
    }

    public final void T0() {
        this.isMetricUnitUnit.postValue(Boolean.valueOf(fwk.L()));
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> U() {
        return this.oFootballRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> V() {
        return this.oMountainClimbingRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> W() {
        return this.oPingPongRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> X() {
        return this.oRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> Y() {
        return this.oRopeSkippingRecords;
    }

    @NotNull
    public final LiveData<TrackMetadataStat> Z() {
        return this.oRunRecord;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> a0() {
        return this.oSwimmingRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> b0() {
        return this.oTennisRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> c0() {
        return this.oWalkRecords;
    }

    @NotNull
    public final MutableLiveData<SportsHomeRecordData> d0() {
        return this.oYogaRecords;
    }

    public final long e0(LocalDate date) {
        return RangesKt.coerceAtLeast(date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0L);
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> f0() {
        return this.totalBasketBallStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> g0() {
        return this.totalFitnessStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> h0() {
        return this.totalFootballStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> i0() {
        return this.totalMonthBasketBallStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> j0() {
        return this.totalMonthFitnessStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> k0() {
        return this.totalMonthFootballStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> l0() {
        return this.totalMonthMountainClimbingStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> m0() {
        return this.totalMonthPingPongStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> n0() {
        return this.totalMonthRopeSkippingStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> o0() {
        return this.totalMonthSwimmingStat;
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        Job job = this.exerciseLoadQueryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.fatMaxQueryJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        super.onCleared();
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> p0() {
        return this.totalMonthTennisStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> q0() {
        return this.totalMonthYogaStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> r0() {
        return this.totalMountainClimbingStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> s0() {
        return this.totalPingPongStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> t0() {
        return this.totalRopeSkippingStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> u0() {
        return this.totalSwimmingStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> v0() {
        return this.totalTennisStat;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> w0() {
        return this.totalYogaStat;
    }

    @NotNull
    public final MutableLiveData<Integer> x0() {
        return this.mSportMode;
    }

    @NotNull
    public final MutableLiveData<Boolean> y0() {
        return this.isExerciseShowed;
    }

    public final void z() {
        HashMap map = new HashMap();
        map.put(600010, 0);
        HashMap map2 = new HashMap();
        map2.put(600011, 0);
        HashMap map3 = new HashMap();
        map3.put(600012, 0);
        HashMap map4 = new HashMap();
        map4.put(600013, 0);
        HashMap map5 = new HashMap();
        map5.put(600014, 0);
        io.reactivex.rxjava3.disposables.a aVarC = ocd.Z0(this.repository.b(map), this.repository.b(map2), this.repository.b(map3), this.repository.b(map4), this.repository.b(map5), b.a).E(new c()).c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "subscribe(...)");
        n(aVarC);
    }

    @NotNull
    public final MutableLiveData<Boolean> z0() {
        return this.isMetricUnitUnit;
    }
}
