package com.heytap.sports.record.list;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.utils.TimeExtensionKt;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$string;
import com.heytap.sports.record.list.SportRecordListFragment;
import com.heytap.sports.record.list.SportRecordListFragment.c;
import com.heytap.sports.record.list.bean.RecordStatisticsBean;
import com.heytap.sports.record.list.ui.SportRecordListComposeKt;
import com.heytap.sports.record.list.vm.SportRecordListViewModel;
import com.heytap.sports.record.list.widget.SportRecordListEmptyWithOperation;
import com.heytap.sports.record.stat.SportRecordsStatisticsActivity;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.SportItemUiInfo;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.eek;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fek;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.s35;
import com.oplus.aiunit.vision.to3;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002¤\u0001\b\u0007\u0018\u0000 ®\u00012\u00020\u0001:\u0004¯\u0001°\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J2\u0010\r\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J)\u0010\u001f\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u0010\u0003JJ\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)002\u0018\u00102\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)002\f\u00103\u001a\b\u0012\u0004\u0012\u00020*0)H\u0082@¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001dH\u0014¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0003J\u001d\u0010C\u001a\u00020\u00042\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0AH\u0007¢\u0006\u0004\bC\u0010DJ#\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010F2\u0006\u0010E\u001a\u00020\u000f¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u0002062\u0006\u0010E\u001a\u00020\u0013¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0004¢\u0006\u0004\bK\u0010\u0003J\u0017\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u000206H\u0016¢\u0006\u0004\bM\u00109J\r\u0010N\u001a\u00020\u0004¢\u0006\u0004\bN\u0010\u0003J\r\u0010O\u001a\u00020\u0004¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010\u0003J\u000f\u0010Q\u001a\u00020\u0004H\u0016¢\u0006\u0004\bQ\u0010\u0003J\u000f\u0010R\u001a\u00020\u0004H\u0002¢\u0006\u0004\bR\u0010\u0003J\u000f\u0010S\u001a\u00020\u0004H\u0002¢\u0006\u0004\bS\u0010\u0003R\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010b\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010h\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010e\u001a\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR-\u0010\u0081\u0001\u001a\u00020!2\u0006\u0010{\u001a\u00020!8B@BX\u0082\u008e\u0002¢\u0006\u0013\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010$R\u001d\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010}RF\u0010\u0087\u0001\u001a2\u0012-\u0012+\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)00j\u0015\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)`\u0085\u00010\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010}R5\u0010\u008c\u0001\u001a \u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0088\u0001j\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009e\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010aR'\u0010£\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0007\u0012\u0005\u0018\u00010 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010§\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0017\u0010ª\u0001\u001a\u0002068BX\u0082\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001¨\u0006·\u0001²\u0006\u000f\u0010±\u0001\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u00066\u0010²\u0001\u001a+\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)00j\u0015\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002010)`\u0085\u00018\nX\u008a\u0084\u0002²\u0006\r\u0010³\u0001\u001a\u0002068\nX\u008a\u0084\u0002²\u0006\u000e\u0010µ\u0001\u001a\u00030´\u00018\nX\u008a\u0084\u0002²\u0006\u0012\u0010¶\u0001\u001a\u0005\u0018\u00010 \u00018\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/sports/record/list/SportRecordListFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "M0", "(Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TypedValues.CycleType.S_WAVE_OFFSET, "offsetChange", "U0", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "timestamp", "U2", "(J)V", "Ljava/time/LocalDate;", "selectDate", "d3", "(Ljava/time/LocalDate;)V", "N2", "date", "K2", "", "recordId", "sportName", "", "sportMode", "T2", "(Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;", "bean", "L2", "(Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;)V", "Lcom/oplus/aiunit/vision/eek;", "result", "O2", "(Lcom/oplus/aiunit/vision/eek;)V", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "list", "P2", "(Ljava/util/List;)V", "S2", "s2", "Ljava/util/LinkedHashMap;", "Lcom/oplus/aiunit/vision/qdk;", "originData", "moreData", "J2", "(Ljava/util/LinkedHashMap;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "hasData", "Y2", "(Z)V", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lkotlin/Function0;", "offsetProvider", "q1", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "dateTime", "Lkotlin/Pair;", "X1", "(J)Lkotlin/Pair;", "E2", "(Ljava/time/LocalDate;)Z", "G2", "hidden", "onHiddenChanged", "a3", "b3", Constants.JS_ACTION_ON_RESUME, "onDestroy", "g3", "h3", "Lcom/heytap/sporthealth/blib/weiget/jlayout/MultiStateLayout;", "n", "Lcom/heytap/sporthealth/blib/weiget/jlayout/MultiStateLayout;", "mStateLayout", "o", "I", "mSportMode", TtmlNode.TAG_P, "Ljava/lang/Long;", "mRecordStartTime", "q", "mDefaultLoadDateTime", "r", "Z", "mDataSyncReceived", "Lcom/heytap/sports/record/list/vm/SportRecordListViewModel;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "m2", "()Lcom/heytap/sports/record/list/vm/SportRecordListViewModel;", "mFragmentViewModel", "Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "t", "p2", "()Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "statVM", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "u", "Y1", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "calendarPanelViewModel", "Landroidx/compose/ui/platform/ComposeView;", "v", "Landroidx/compose/ui/platform/ComposeView;", "composeContentView", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "w", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "<set-?>", "x", "Landroidx/compose/runtime/MutableState;", "h2", "()Lcom/heytap/sports/record/list/bean/RecordStatisticsBean;", "c3", "headerStatisticsData", "Landroidx/compose/runtime/MutableState;", "y", "loadFinish", "Lkotlin/collections/LinkedHashMap;", "z", "allRecordsData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/HashMap;", "mMonthGroupMap", "Lkotlinx/coroutines/CoroutineScope;", "B", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "setCoroutineScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "coroutineScope", "Landroidx/compose/foundation/lazy/LazyListState;", "C", "Landroidx/compose/foundation/lazy/LazyListState;", "n2", "()Landroidx/compose/foundation/lazy/LazyListState;", "setRecordsListState", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "recordsListState", "D", "showStatClickItem", "Ljava/util/WeakHashMap;", "Landroid/graphics/Bitmap;", ExifInterface.LONGITUDE_EAST, "Ljava/util/WeakHashMap;", "trackImgMap", "com/heytap/sports/record/list/SportRecordListFragment$mReceiver$1", UserInfo.SEX_FEMALE, "Lcom/heytap/sports/record/list/SportRecordListFragment$mReceiver$1;", "mReceiver", "B2", "()Z", "isNotShowLoading", "Z1", "()Ljava/lang/String;", "dateKey", "G", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "dynamicH", "data", "isLoadFinish", "Lcom/oplus/aiunit/vision/fek;", "headerInfo", "bitmap", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListFragment.kt\ncom/heytap/sports/record/list/SportRecordListFragment\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,949:1\n81#2:950\n107#2,2:951\n81#2:1052\n107#2,2:1053\n81#2:1055\n81#2:1056\n81#2:1057\n81#2:1071\n107#2,2:1072\n1#3:953\n1225#4,6:954\n1225#4,6:960\n1225#4,6:966\n1225#4,6:973\n1225#4,6:979\n1225#4,3:990\n1228#4,3:996\n1225#4,6:1000\n1225#4,6:1006\n1225#4,6:1058\n1225#4,6:1065\n1225#4,6:1074\n77#5:972\n481#6:985\n480#6,4:986\n484#6,2:993\n488#6:999\n480#7:995\n216#8:1012\n217#8:1016\n216#8,2:1017\n1878#9,3:1013\n1878#9,3:1019\n1563#9:1022\n1634#9,3:1023\n1869#9:1026\n1870#9:1034\n1068#9:1035\n1869#9:1036\n774#9:1037\n865#9,2:1038\n1563#9:1040\n1634#9,3:1041\n1563#9:1044\n1634#9,3:1045\n774#9:1048\n865#9,2:1049\n1870#9:1051\n1878#9,2:1080\n1880#9:1094\n382#10,7:1027\n154#11:1064\n174#12,12:1082\n*S KotlinDebug\n*F\n+ 1 SportRecordListFragment.kt\ncom/heytap/sports/record/list/SportRecordListFragment\n*L\n169#1:950\n169#1:951,2\n278#1:1052\n278#1:1053,2\n315#1:1055\n317#1:1056\n329#1:1057\n386#1:1071\n386#1:1072,2\n278#1:954,6\n283#1:960,6\n286#1:966,6\n315#1:973,6\n317#1:979,6\n318#1:990,3\n318#1:996,3\n329#1:1000,6\n344#1:1006,6\n348#1:1058,6\n369#1:1065,6\n411#1:1074,6\n298#1:972\n318#1:985\n318#1:986,4\n318#1:993,2\n318#1:999\n318#1:995\n556#1:1012\n556#1:1016\n589#1:1017,2\n559#1:1013,3\n640#1:1019,3\n815#1:1022\n815#1:1023,3\n822#1:1026\n822#1:1034\n835#1:1035\n838#1:1036\n846#1:1037\n846#1:1038,2\n849#1:1040\n849#1:1041,3\n864#1:1044\n864#1:1045,3\n865#1:1048\n865#1:1049,2\n838#1:1051\n353#1:1080,2\n353#1:1094\n823#1:1027,7\n358#1:1064\n373#1:1082,12\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordListFragment extends BaseFragment {

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int H = 8;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public CoroutineScope coroutineScope;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public LazyListState recordsListState;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public MultiStateLayout mStateLayout;

    /* renamed from: o, reason: from kotlin metadata */
    public int mSportMode;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Long mRecordStartTime;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Long mDefaultLoadDateTime;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean mDataSyncReceived;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public ComposeView composeContentView;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy mFragmentViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wmk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordListFragment.H2(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy statVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xmk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordListFragment.j3(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy calendarPanelViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ymk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordListFragment.U1(this.i);
        }
    });

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState headerStatisticsData = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new RecordStatisticsBean(0, 0, 0, 0, 0, 0, 63, null), null, 2, null);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> loadFinish = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final MutableState<LinkedHashMap<Long, List<SportItemUiInfo>>> allRecordsData = SnapshotStateKt.mutableStateOf(new LinkedHashMap(), SnapshotStateKt.neverEqualPolicy());

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Long, Long> mMonthGroupMap = new HashMap<>();

    /* renamed from: D, reason: from kotlin metadata */
    public boolean showStatClickItem = true;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final WeakHashMap<String, Bitmap> trackImgMap = new WeakHashMap<>();

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final SportRecordListFragment$mReceiver$1 mReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.record.list.SportRecordListFragment$mReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String string = Objects.toString(intent.getAction(), "");
            if (Intrinsics.areEqual(string, "com.heytap.health.action_sync")) {
                if (2 == intent.getIntExtra("com.heytap.health.action_sync_status", 0)) {
                    f2b.c("SportRecordListFragment", "onReceive：收到健身数据同步结束的广播 " + this.a);
                    this.a.a3();
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(string, "com.heytap.health.action_data_refresh") && 2 == intent.getIntExtra("refresh_type", 0)) {
                f2b.c("SportRecordListFragment", "onReceive：收到 运动记录 的广播 " + this.a);
                this.a.a3();
            }
        }
    };

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/record/list/SportRecordListFragment$a;", "", "<init>", "()V", "", "trainType", "", "name", "", "dateTime", "Lcom/heytap/sports/record/list/SportRecordListFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILjava/lang/String;Ljava/lang/Long;)Lcom/heytap/sports/record/list/SportRecordListFragment;", "TAG", "Ljava/lang/String;", "CALENDAR_FRG_TAG", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportRecordListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListFragment.kt\ncom/heytap/sports/record/list/SportRecordListFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,949:1\n1#2:950\n*E\n"})
    /* renamed from: com.heytap.sports.record.list.SportRecordListFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportRecordListFragment a(int trainType, @NotNull String name, @Nullable Long dateTime) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = new Bundle();
            f2b.c("SportRecordListFragment", "getInstance:" + trainType + " name:" + name);
            bundle.putInt("sport_mode", trainType);
            bundle.putString("sport_mode_name", name);
            if (dateTime != null) {
                bundle.putLong("sport_date_time", dateTime.longValue());
            }
            SportRecordListFragment sportRecordListFragment = new SportRecordListFragment();
            sportRecordListFragment.setArguments(bundle);
            return sportRecordListFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/record/list/SportRecordListFragment$b;", "", "", "hasData", "", "S7", "(Z)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void S7(boolean hasData);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function0<Unit> {
        public final /* synthetic */ SportItemUiInfo j;

        public c(SportItemUiInfo sportItemUiInfo) {
            this.j = sportItemUiInfo;
        }

        public final void a() {
            SportRecordListFragment.this.T2(this.j.getRecordId(), this.j.getSportName(), this.j.getSportMode());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/record/list/SportRecordListFragment$d", "Lcom/heytap/sporthealth/blib/weiget/jlayout/OnStateClickListener;", "", "layoutState", "", "o2", "(I)V", "L6", "()V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements OnStateClickListener {
        public d() {
        }

        @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
        public void L6() {
        }

        @Override // com.heytap.sporthealth.blib.weiget.jlayout.OnStateClickListener
        public void o2(int layoutState) {
            SportRecordListFragment.this.a3();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportRecordListFragment.kt\ncom/heytap/sports/record/list/SportRecordListFragment\n*L\n1#1,328:1\n836#2,2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Map.Entry entry = (Map.Entry) t2;
            f2b.c("SportRecordListFragment", "mixMoreData(): sortedBy key = " + entry.getKey());
            Long l = (Long) entry.getKey();
            Map.Entry entry2 = (Map.Entry) t;
            f2b.c("SportRecordListFragment", "mixMoreData(): sortedBy key = " + entry2.getKey());
            return ComparisonsKt.compareValues(l, (Long) entry2.getKey());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public f(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Ljava/time/LocalDate;", "sportType", "", "startTime", "", "endTime"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$initData$1", f = "SportRecordListFragment.kt", i = {0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE}, m = "invokeSuspend", n = {"sportType", "startTime", "endTime"}, s = {"I$0", "J$0", "J$1"})
    /* renamed from: com.heytap.sports.record.list.SportRecordListFragment$initData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function4<Integer, Long, Long, Continuation<? super Set<? extends LocalDate>>, Object> {
        /* synthetic */ int I$0;
        /* synthetic */ long J$0;
        /* synthetic */ long J$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(4, continuation);
        }

        public final Object invoke(int i, long j, long j2, Continuation<? super Set<LocalDate>> continuation) {
            AnonymousClass1 anonymousClass1 = SportRecordListFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.I$0 = i;
            anonymousClass1.J$0 = j;
            anonymousClass1.J$1 = j2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            long j = this.J$0;
            long j2 = this.J$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            SportStatisticsViewModel sportStatisticsViewModelP2 = SportRecordListFragment.this.p2();
            Pair<Long, Long> pair = TuplesKt.to(Boxing.boxLong(j), Boxing.boxLong(j2));
            this.I$0 = i;
            this.J$0 = j;
            this.J$1 = j2;
            this.label = 1;
            Object objD = sportStatisticsViewModelP2.D(i, pair, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Long l2, Continuation<? super Set<? extends LocalDate>> continuation) {
            return invoke(num.intValue(), l.longValue(), l2.longValue(), (Continuation<? super Set<LocalDate>>) continuation);
        }
    }

    public static final SportRecordListViewModel H2(SportRecordListFragment sportRecordListFragment) {
        return (SportRecordListViewModel) new ViewModelProvider(sportRecordListFragment).get(SportRecordListViewModel.class);
    }

    public static final void M2(SportRecordListFragment sportRecordListFragment) {
        if (sportRecordListFragment.getContext() != null) {
            EvaluateHelper evaluateHelper = EvaluateHelper.a;
            Context context = sportRecordListFragment.getContext();
            Context context2 = sportRecordListFragment.getContext();
            evaluateHelper.i(context, context2 != null ? context2.getString(R$string.sports_exercise_duration) : null);
        }
    }

    public static final float P0(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void Q0(MutableState<Float> mutableState, float f2) {
        mutableState.setValue(Float.valueOf(f2));
    }

    public static final float R0(MutableState mutableState) {
        return P0(mutableState);
    }

    public static final Unit S0(MutableState mutableState, float f2) {
        f2b.c("SportRecordListFragment", "SportRecordsList() : offsetChange=" + f2);
        if (f2 > 0.0f || (f2 == 0.0f && P0(mutableState) > 0.0f)) {
            Q0(mutableState, f2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit T0(SportRecordListFragment sportRecordListFragment, int i, Composer composer, int i2) {
        sportRecordListFragment.M0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final CalendarPanelViewModel U1(SportRecordListFragment sportRecordListFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportRecordListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CalendarPanelViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CalendarPanelViewModel.class);
    }

    public static final LinkedHashMap<Long, List<SportItemUiInfo>> V0(MutableState<LinkedHashMap<Long, List<SportItemUiInfo>>> mutableState) {
        return mutableState.getValue();
    }

    public static final boolean W0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final fek X0(SportRecordListFragment sportRecordListFragment) {
        f2b.c("SportRecordListFragment", "SportRecordsList() : derivedStateOf header = " + sportRecordListFragment.h2());
        return sportRecordListFragment.m2().y(sportRecordListFragment.h2());
    }

    public static final fek Z0(State<? extends fek> state) {
        return state.getValue();
    }

    private final String Z1() {
        return "RecordList" + this.mSportMode;
    }

    public static final Unit a1(final SportRecordListFragment sportRecordListFragment, final State state, MutableState mutableState, MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-227991423, true, new Function3() { // from class: com.oplus.aiunit.vision.pmk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportRecordListFragment.b1(this.i, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        Set<Map.Entry<Long, List<SportItemUiInfo>>> setEntrySet = V0(mutableState).entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        final int i = 0;
        for (Object obj : setEntrySet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            final Long l = (Long) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            final List list = (List) value;
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1609145876, true, new Function3() { // from class: com.oplus.aiunit.vision.qmk
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SportRecordListFragment.e1(i, (LazyItemScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
            LazyListScope.stickyHeader$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1432640623, true, new Function3() { // from class: com.oplus.aiunit.vision.rmk
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SportRecordListFragment.f1(l, sportRecordListFragment, (LazyItemScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
            LazyColumn.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.heytap.sports.record.list.SportRecordListFragment$SportRecordsList$lambda$46$lambda$45$lambda$42$$inlined$itemsIndexed$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                @Nullable
                public final Object invoke(int i3) {
                    list.get(i3);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.heytap.sports.record.list.SportRecordListFragment$SportRecordsList$lambda$46$lambda$45$lambda$42$$inlined$itemsIndexed$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@NotNull LazyItemScope lazyItemScope, int i3, @Nullable Composer composer, int i4) {
                    int i5;
                    Composer composer2;
                    if ((i4 & 14) == 0) {
                        i5 = (composer.changed(lazyItemScope) ? 4 : 2) | i4;
                    } else {
                        i5 = i4;
                    }
                    if ((i4 & 112) == 0) {
                        i5 |= composer.changed(i3) ? 32 : 16;
                    }
                    if ((i5 & 731) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1091073711, i5, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:183)");
                    }
                    SportItemUiInfo sportItemUiInfo = (SportItemUiInfo) list.get(i3);
                    composer.startReplaceGroup(-677822051);
                    f2b.c("SportRecordListFragment", "SportRecordsList() : item index=" + i3);
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(i3 == 0 ? 4 : 10)), composer, 0);
                    boolean zChangedInstance = composer.changedInstance(sportRecordListFragment) | composer.changed(sportItemUiInfo);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = sportRecordListFragment.new c(sportItemUiInfo);
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    if (bfk.j(sportRecordListFragment.mSportMode)) {
                        composer.startReplaceGroup(-677279211);
                        Object objRememberedValue2 = composer.rememberedValue();
                        Composer.Companion companion = Composer.INSTANCE;
                        if (objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        MutableState mutableState3 = (MutableState) objRememberedValue2;
                        Bitmap bitmapJ1 = SportRecordListFragment.j1(mutableState3);
                        boolean zChangedInstance2 = composer.changedInstance(sportRecordListFragment) | composer.changed(sportItemUiInfo);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new SportRecordListFragment$SportRecordsList$1$1$2$3$1$1(sportRecordListFragment, sportItemUiInfo, mutableState3, null);
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        EffectsKt.LaunchedEffect(bitmapJ1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
                        composer2 = composer;
                        SportRecordListComposeKt.r(sportItemUiInfo, SportRecordListFragment.j1(mutableState3), function0, composer2, 0, 0);
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composer;
                        composer2.startReplaceGroup(-676418992);
                        SportRecordListComposeKt.j(sportItemUiInfo, function0, composer2, 0, 0);
                        composer2.endReplaceGroup();
                    }
                    composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            i = i2;
        }
        if (W0(mutableState2)) {
            f2b.c("SportRecordListFragment", "SportRecordsList() : launchMoreFinish");
            LazyListScope.item$default(LazyColumn, null, null, to3.a.b(), 3, null);
        } else {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1175488356, true, new Function3() { // from class: com.oplus.aiunit.vision.smk
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SportRecordListFragment.n1(this.i, (LazyItemScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit b1(final SportRecordListFragment sportRecordListFragment, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-227991423, i, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportRecordsList.<anonymous>.<anonymous>.<anonymous> (SportRecordListFragment.kt:347)");
            }
            fek fekVarZ0 = Z0(state);
            boolean z = sportRecordListFragment.showStatClickItem;
            boolean zChangedInstance = composer.changedInstance(sportRecordListFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.tmk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListFragment.c1(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            SportRecordListComposeKt.o(fekVarZ0, z, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit c1(SportRecordListFragment sportRecordListFragment) {
        sportRecordListFragment.N2();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit e1(int i, LazyItemScope item, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609145876, i2, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportRecordsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SportRecordListFragment.kt:357)");
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(i == 0 ? 12 : 20)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f1(final Long l, final SportRecordListFragment sportRecordListFragment, LazyItemScope stickyHeader, Composer composer, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1432640623, i, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportRecordsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SportRecordListFragment.kt:360)");
            }
            f2b.c("SportRecordListFragment", "SportRecordsList() : sticky() month=" + l);
            SportRecordListViewModel sportRecordListViewModelM2 = sportRecordListFragment.m2();
            FragmentActivity fragmentActivityRequireActivity = sportRecordListFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            int i2 = sportRecordListFragment.mSportMode;
            long jLongValue = l.longValue();
            Long l2 = sportRecordListFragment.mMonthGroupMap.get(l);
            Pair<String, String> pairZ = sportRecordListViewModelM2.z(fragmentActivityRequireActivity, i2, jLongValue, l2 != null ? l2.longValue() : 0L);
            String strComponent1 = pairZ.component1();
            String strComponent2 = pairZ.component2();
            boolean zChangedInstance = composer.changedInstance(sportRecordListFragment) | composer.changed(l.longValue());
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vmk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListFragment.i1(this.i, l);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            SportRecordListComposeKt.u(strComponent1, strComponent2, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void g3() {
        this.allRecordsData.setValue(new LinkedHashMap<>());
        MultiStateLayout multiStateLayout = this.mStateLayout;
        if (multiStateLayout != null) {
            multiStateLayout.n();
        }
        View view = getView();
        TextView textView = view != null ? (TextView) view.findViewById(R$id.j_multity_empt_msg) : null;
        if (textView != null) {
            textView.setText(com.heytap.health.sport.R$string.fit_no_message);
        }
        Y2(false);
    }

    private final void h3() {
        MultiStateLayout multiStateLayout = this.mStateLayout;
        if (multiStateLayout != null) {
            multiStateLayout.r();
        }
    }

    public static final Unit i1(SportRecordListFragment sportRecordListFragment, Long l) {
        sportRecordListFragment.U2(l.longValue());
        return Unit.INSTANCE;
    }

    public static final Bitmap j1(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    public static final SportStatisticsViewModel j3(SportRecordListFragment sportRecordListFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportRecordListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportStatisticsViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportStatisticsViewModel.class);
    }

    public static final void k1(MutableState<Bitmap> mutableState, Bitmap bitmap) {
        mutableState.setValue(bitmap);
    }

    @Composable
    public static final Unit n1(SportRecordListFragment sportRecordListFragment, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1175488356, i, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportRecordsList.<anonymous>.<anonymous>.<anonymous> (SportRecordListFragment.kt:410)");
            }
            Unit unit = Unit.INSTANCE;
            boolean zChangedInstance = composer.changedInstance(sportRecordListFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new SportRecordListFragment$SportRecordsList$1$1$3$1$1(sportRecordListFragment, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit o1(SportRecordListFragment sportRecordListFragment, Function1 function1, int i, Composer composer, int i2) {
        sportRecordListFragment.U0(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit r1(SportRecordListFragment sportRecordListFragment, Function0 function0, int i, Composer composer, int i2) {
        sportRecordListFragment.q1(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit t2(SportRecordListFragment sportRecordListFragment, eek eekVar) {
        Intrinsics.checkNotNull(eekVar);
        sportRecordListFragment.O2(eekVar);
        return Unit.INSTANCE;
    }

    public static final Unit w2(SportRecordListFragment sportRecordListFragment, RecordStatisticsBean recordStatisticsBean) {
        Intrinsics.checkNotNull(recordStatisticsBean);
        sportRecordListFragment.L2(recordStatisticsBean);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit x2(SportRecordListFragment sportRecordListFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1969825067, i, -1, "com.heytap.sports.record.list.SportRecordListFragment.initView.<anonymous>.<anonymous> (SportRecordListFragment.kt:218)");
            }
            if (sportRecordListFragment.allRecordsData.getValue().isEmpty()) {
                composer.startReplaceGroup(-929267283);
            } else {
                composer.startReplaceGroup(-920308841);
                sportRecordListFragment.M0(composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit z2(SportRecordListFragment sportRecordListFragment, CalendarPanelViewModel.DateSelectedData dateSelectedData) {
        f2b.o("SportRecordListFragment", "calendarPanelViewModel click:" + dateSelectedData + " ?= " + sportRecordListFragment.Z1());
        if (!Intrinsics.areEqual(dateSelectedData.getKey(), sportRecordListFragment.Z1())) {
            return Unit.INSTANCE;
        }
        sportRecordListFragment.K2(dateSelectedData.getDate());
        Fragment fragmentFindFragmentByTag = sportRecordListFragment.getParentFragmentManager().findFragmentByTag("calendar_frg_tag");
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public final boolean B2() {
        MultiStateLayout multiStateLayout = this.mStateLayout;
        if (multiStateLayout == null) {
            return false;
        }
        Intrinsics.checkNotNull(multiStateLayout);
        return !multiStateLayout.i();
    }

    public final boolean E2(@NotNull LocalDate dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        LocalDateTime localDateTimeAtStartOfDay = dateTime.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        Pair<Integer, Integer> pairX1 = X1(s35.a(localDateTimeAtStartOfDay));
        if (pairX1 == null) {
            return false;
        }
        int iIntValue = pairX1.component1().intValue();
        int iIntValue2 = pairX1.component2().intValue();
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SportRecordListFragment$jumpToDate$1(this, iIntValue, iIntValue2, null), 3, null);
        }
        pqc.a().a("moduleid", 3).a("position1", 2).a("element", dateTime.toString()).b();
        return true;
    }

    public final void G2() {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        int size = this.allRecordsData.getValue().entrySet().size() - 1;
        Set<Map.Entry<Long, List<SportItemUiInfo>>> setEntrySet = this.allRecordsData.getValue().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        int i = 0;
        for (Object obj : setEntrySet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i == size) {
                CoroutineScope coroutineScope = this.coroutineScope;
                if (coroutineScope != null) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SportRecordListFragment$jumpToListBottomMonth$1$1(intRef, i, this, null), 3, null);
                    return;
                }
                return;
            }
            intRef.element = intRef.element + ((List) entry.getValue()).size() + 2;
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J2(LinkedHashMap<Long, List<SportItemUiInfo>> linkedHashMap, List<? extends TrackMetadataStat> list, Continuation<? super LinkedHashMap<Long, List<SportItemUiInfo>>> continuation) {
        SportRecordListFragment$mixMoreData$1 sportRecordListFragment$mixMoreData$1;
        List<? extends TrackMetadataStat> list2;
        LinkedHashMap<Long, List<SportItemUiInfo>> linkedHashMap2;
        Set<Map.Entry<? extends Long, ? extends Long>> setEntrySet;
        List<Map.Entry> listSortedWith;
        if (continuation instanceof SportRecordListFragment$mixMoreData$1) {
            sportRecordListFragment$mixMoreData$1 = (SportRecordListFragment$mixMoreData$1) continuation;
            int i = sportRecordListFragment$mixMoreData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportRecordListFragment$mixMoreData$1.label = i - Integer.MIN_VALUE;
            } else {
                sportRecordListFragment$mixMoreData$1 = new SportRecordListFragment$mixMoreData$1(this, continuation);
            }
        }
        Object objG = sportRecordListFragment$mixMoreData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportRecordListFragment$mixMoreData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            f2b.c("SportRecordListFragment", "mixMoreData(): start groupBy month");
            SportRecordListViewModel sportRecordListViewModelM2 = m2();
            int i3 = this.mSportMode;
            TrackMetadataStat trackMetadataStat = (TrackMetadataStat) CollectionsKt.lastOrNull((List) list);
            Long lBoxLong = trackMetadataStat != null ? Boxing.boxLong(trackMetadataStat.getStartTimestamp()) : null;
            TrackMetadataStat trackMetadataStat2 = (TrackMetadataStat) CollectionsKt.firstOrNull((List) list);
            Long lBoxLong2 = trackMetadataStat2 != null ? Boxing.boxLong(trackMetadataStat2.getStartTimestamp()) : null;
            sportRecordListFragment$mixMoreData$1.L$0 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            sportRecordListFragment$mixMoreData$1.L$1 = list;
            sportRecordListFragment$mixMoreData$1.L$2 = linkedHashMap;
            sportRecordListFragment$mixMoreData$1.label = 1;
            objG = sportRecordListViewModelM2.G(i3, lBoxLong, lBoxLong2, sportRecordListFragment$mixMoreData$1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
            linkedHashMap2 = linkedHashMap;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedHashMap2 = (LinkedHashMap) sportRecordListFragment$mixMoreData$1.L$2;
            list2 = (List) sportRecordListFragment$mixMoreData$1.L$1;
            ResultKt.throwOnFailure(objG);
        }
        Map map = (Map) objG;
        Map<? extends Long, ? extends Long> mutableMap = map != null ? MapsKt.toMutableMap(map) : null;
        List<? extends TrackMetadataStat> list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TrackMetadataStat) it.next()).getStartTimestamp()), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            arrayList.add(Boxing.boxLong(z45.n(z45.o(localDate))));
        }
        Iterator it2 = CollectionsKt.toSet(arrayList).iterator();
        while (it2.hasNext()) {
            long jLongValue = ((Number) it2.next()).longValue();
            if (mutableMap != null) {
                Long lBoxLong3 = Boxing.boxLong(jLongValue);
                Long lBoxLong4 = mutableMap.get(lBoxLong3);
                if (lBoxLong4 == null) {
                    f2b.c("SportRecordListFragment", "mixMoreData(): insert empty stat data time=" + jLongValue);
                    lBoxLong4 = Boxing.boxLong(0L);
                    mutableMap.put(lBoxLong3, lBoxLong4);
                }
            }
        }
        if (mutableMap != null) {
            this.mMonthGroupMap.putAll(mutableMap);
        }
        if (mutableMap != null && (setEntrySet = mutableMap.entrySet()) != null && (listSortedWith = CollectionsKt.sortedWith(setEntrySet, new e())) != null) {
            for (Map.Entry entry : listSortedWith) {
                f2b.c("SportRecordListFragment", "mixMoreData(): forEach key = " + entry.getKey());
                long jLongValue2 = ((Number) entry.getKey()).longValue();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jLongValue2);
                calendar.add(2, 1);
                long timeInMillis = calendar.getTimeInMillis();
                ArrayList<TrackMetadataStat> arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    long startTimestamp = ((TrackMetadataStat) obj).getStartTimestamp();
                    if (jLongValue2 <= startTimestamp && startTimestamp < timeInMillis) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (TrackMetadataStat trackMetadataStat3 : arrayList2) {
                    RecordStatisticsBean recordStatisticsBeanH2 = bfk.j(trackMetadataStat3.getSportMode()) ? h2() : null;
                    FragmentActivity activity = getActivity();
                    if (activity == null) {
                        f2b.g("SportRecordListFragment", "mixMoreData(): activity is null");
                        return new LinkedHashMap();
                    }
                    arrayList3.add(m2().A(activity, trackMetadataStat3, recordStatisticsBeanH2));
                }
                List<SportItemUiInfo> listEmptyList = linkedHashMap2.get(Boxing.boxLong(jLongValue2));
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<SportItemUiInfo> list4 = listEmptyList;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((SportItemUiInfo) it3.next()).getRecordId());
                }
                Set set = CollectionsKt.toSet(arrayList4);
                Long lBoxLong5 = Boxing.boxLong(jLongValue2);
                List<SportItemUiInfo> list5 = listEmptyList;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (!set.contains(((SportItemUiInfo) obj2).getRecordId())) {
                        arrayList5.add(obj2);
                    }
                }
                linkedHashMap2.put(lBoxLong5, CollectionsKt.plus((Collection) list5, (Iterable) arrayList5));
            }
        }
        return linkedHashMap2;
    }

    public final void K2(LocalDate date) {
        f2b.c("SportRecordListFragment", "onDateSelectChange() date:" + date);
        boolean zE2 = E2(date);
        if (this.loadFinish.getValue().booleanValue() && !zE2) {
            G2();
        }
        if (zE2 || this.loadFinish.getValue().booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportRecordListFragment$onDateSelectChange$1(this, date, null), 3, null);
    }

    public final void L2(RecordStatisticsBean bean) {
        f2b.c("SportRecordListFragment", "onHeadItemChanged:" + bean);
        c3(bean);
        if (this.mSportMode != -2 || bean.getTotalDuration() < 360000000) {
            return;
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kmk
            @Override // java.lang.Runnable
            public final void run() {
                SportRecordListFragment.M2(this.i);
            }
        }, 500L);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void M0(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(395167939);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(395167939, i2, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportListPage (SportRecordListFragment.kt:275)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.bnk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(SportRecordListFragment.R0(mutableState));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            int i3 = ((i2 << 3) & 112) | 6;
            q1((Function0) objRememberedValue2, composerStartRestartGroup, i3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.cnk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordListFragment.S0(mutableState, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            U0((Function1) objRememberedValue3, composerStartRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dnk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordListFragment.T0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void N2() {
        f2b.c("SportRecordListFragment", "onHeaderStatisticsClick() sportType:" + this.mSportMode);
        pqc.a().a("moduleid", 2).b();
        Set<Map.Entry<Long, List<SportItemUiInfo>>> setEntrySet = this.allRecordsData.getValue().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
        Long l = entry != null ? (Long) entry.getKey() : null;
        Postcard postcardWithInt = u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_SPORT_TYPE", this.mSportMode).withInt("KEY_INTENT_DEFAULT_TAB", 3);
        if (l != null) {
            postcardWithInt.withLong("KEY_INTENT_DEFAULT_TIME", l.longValue());
        }
        postcardWithInt.navigation(requireActivity());
    }

    public final void O2(eek result) {
        f2b.c("SportRecordListFragment", "onItemListChanged: type = " + result.getClass());
        if (result instanceof eek.b) {
            f2b.c("SportRecordListFragment", "刷新成功 有数据 ");
            eek.b bVar = (eek.b) result;
            P2(bVar.a());
            if (bVar.getHasMore()) {
                return;
            }
            s2();
            return;
        }
        if (result instanceof eek.a) {
            f2b.c("SportRecordListFragment", "刷新成功 w无数据 ");
            g3();
            return;
        }
        if (!(result instanceof eek.d)) {
            if (!(result instanceof eek.c)) {
                throw new NoWhenBranchMatchedException();
            }
            f2b.c("SportRecordListFragment", "上拉加载 关闭 ");
            s2();
            return;
        }
        f2b.c("SportRecordListFragment", "上拉加载成功 ");
        eek.d dVar = (eek.d) result;
        S2(dVar.b());
        if (dVar.getHasMore()) {
            return;
        }
        s2();
    }

    public final void P2(List<? extends TrackMetadataStat> list) {
        MultiStateLayout multiStateLayout = this.mStateLayout;
        if (multiStateLayout != null) {
            multiStateLayout.s();
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportRecordListFragment$onLoadDefaultSucceed$1(this, list, null), 3, null);
        Y2(!list.isEmpty());
    }

    public final void S2(List<? extends TrackMetadataStat> list) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportRecordListFragment$onLoadMoreSuccess$1(this, list, null), 3, null);
    }

    public final void T2(String recordId, String sportName, int sportMode) {
        f2b.c("SportRecordListFragment", "report sport name:" + sportName);
        pqc.a().a("moduleid", 4).a("element", sportName).b();
        if (recordId == null || recordId.length() == 0) {
            f2b.o("SportRecordListFragment", "history list onItemClick:recordId empty ");
        } else {
            u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", recordId).withInt("EXTRA_KEY_MOVEMENT_TYPE", sportMode).navigation(requireActivity(), sportMode);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void U0(final Function1<? super Float, Unit> function1, Composer composer, final int i) {
        int i2;
        LazyListState lazyListStateRememberLazyListState;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2031980781);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2031980781, i2, -1, "com.heytap.sports.record.list.SportRecordListFragment.SportRecordsList (SportRecordListFragment.kt:312)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = this.allRecordsData;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = this.loadFinish;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue3 = compositionScopedCoroutineScopeCanceller;
            }
            this.coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
            if (this.mDefaultLoadDateTime != null) {
                composerStartRestartGroup.startReplaceGroup(1470759148);
                Long l = this.mDefaultLoadDateTime;
                Intrinsics.checkNotNull(l);
                Pair<Integer, Integer> pairX1 = X1(l.longValue());
                if (pairX1 == null) {
                    pairX1 = TuplesKt.to(0, 0);
                }
                int iIntValue = pairX1.component1().intValue();
                int iIntValue2 = pairX1.component2().intValue();
                f2b.c("SportRecordListFragment", "SportRecordsList() : default index=" + iIntValue + "; offset=" + iIntValue);
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(iIntValue, iIntValue2, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1471021222);
                lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                composerStartRestartGroup.endReplaceGroup();
            }
            this.recordsListState = lazyListStateRememberLazyListState;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.oplus.aiunit.vision.mmk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListFragment.X0(this.i);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final State state = (State) objRememberedValue4;
            Modifier modifierG = OverScrollModifierKt.g(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 0.0f, 0.0f, function1, null, 47, null);
            LazyListState lazyListState = this.recordsListState;
            Intrinsics.checkNotNull(lazyListState);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.nmk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportRecordListFragment.a1(this.i, state, mutableState, mutableState2, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierG, lazyListState, null, false, null, null, null, false, (Function1) objRememberedValue5, composer2, 0, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.omk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordListFragment.o1(this.i, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void U2(long timestamp) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
        if (this.mRecordStartTime == null && this.loadFinish.getValue().booleanValue()) {
            Set<Map.Entry<Long, List<SportItemUiInfo>>> setEntrySet = this.allRecordsData.getValue().entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Object value = ((Map.Entry) CollectionsKt.last(setEntrySet)).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            this.mRecordStartTime = Long.valueOf(((SportItemUiInfo) CollectionsKt.last((List) value)).getStartTime());
        }
        if (this.mRecordStartTime == null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportRecordListFragment$onSelectMonthClick$1(this, localDate, null), 3, null);
        } else {
            Intrinsics.checkNotNull(localDate);
            d3(localDate);
        }
        pqc.d().a("moduleid", 3).a("position1", -1).b();
    }

    @Nullable
    public final Pair<Integer, Integer> X1(long dateTime) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(dateTime), ZoneId.systemDefault()).toLocalDate();
        Iterator<Map.Entry<Long, List<SportItemUiInfo>>> it = this.allRecordsData.getValue().entrySet().iterator();
        int i = 1;
        while (it.hasNext()) {
            i += 2;
            int i2 = 0;
            for (Object obj : it.next().getValue()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SportItemUiInfo sportItemUiInfo = (SportItemUiInfo) obj;
                long startTime = sportItemUiInfo.getStartTime();
                LocalDate localDatePlusDays = localDate.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                if (startTime < TimeExtensionKt.getTimeMills(localDatePlusDays)) {
                    f2b.c("SportRecordListFragment", "findItemPositionByTime(): findIndex=" + i + "; recordTime=" + sportItemUiInfo.getStartTime() + "; dateTime=" + localDate);
                    return i2 == 0 ? TuplesKt.to(Integer.valueOf(i - 1), 0) : TuplesKt.to(Integer.valueOf(i - 1), Integer.valueOf(bc6.a(requireActivity(), 68.0f)));
                }
                i++;
                i2 = i3;
            }
        }
        f2b.c("SportRecordListFragment", "findItemPositionByTime(): no found");
        return null;
    }

    public final CalendarPanelViewModel Y1() {
        return (CalendarPanelViewModel) this.calendarPanelViewModel.getValue();
    }

    public final void Y2(boolean hasData) {
        if (getActivity() instanceof b) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.sports.record.list.SportRecordListFragment.OnUpdateForActivity");
            ((b) activity).S7(hasData);
        }
    }

    public final void a3() {
        if (B2()) {
            h3();
            SportRecordListViewModel.L(m2(), this.mSportMode, null, 2, null);
        }
    }

    public final void b3() {
        CoroutineScope coroutineScope;
        if (this.allRecordsData.getValue().isEmpty() || (coroutineScope = this.coroutineScope) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SportRecordListFragment$scrollToListTop$1(this, null), 3, null);
    }

    public final void c3(RecordStatisticsBean recordStatisticsBean) {
        this.headerStatisticsData.setValue(recordStatisticsBean);
    }

    public final void d3(LocalDate selectDate) {
        pqc.d().a("moduleid", 3).a("position1", -1).b();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.calendarDialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment);
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.calendarDialogFragment = cOUIBottomSheetDialogFragment2;
        Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment2);
        cOUIBottomSheetDialogFragment2.setMainPanelFragment(new CalendarPanelFragment(this.mSportMode, selectDate, this.mRecordStartTime, false, Z1()));
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.calendarDialogFragment;
        Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment3);
        cOUIBottomSheetDialogFragment3.show(getParentFragmentManager(), "calendar_frg_tag");
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fit_state_basic_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecordStatisticsBean h2() {
        return (RecordStatisticsBean) this.headerStatisticsData.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        int iIntValue;
        if (getArguments() == null) {
            iIntValue = this.mSportMode;
        } else {
            Bundle arguments = getArguments();
            Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("sport_mode")) : null;
            Intrinsics.checkNotNull(numValueOf);
            iIntValue = numValueOf.intValue();
        }
        this.mSportMode = iIntValue;
        Y1().p(Z1(), new AnonymousClass1(null));
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            long j = arguments2.getLong("sport_date_time");
            if (j != 0) {
                this.mDefaultLoadDateTime = Long.valueOf(j);
            }
        }
        Context context = getContext();
        SportRecordListEmptyWithOperation sportRecordListEmptyWithOperation = context != null ? new SportRecordListEmptyWithOperation(context) : null;
        Context context2 = getContext();
        if (context2 != null && sportRecordListEmptyWithOperation != null) {
            sportRecordListEmptyWithOperation.c(context2, this.mSportMode);
        }
        MultiStateLayout multiStateLayout = this.mStateLayout;
        if (multiStateLayout != null) {
            multiStateLayout.l(sportRecordListEmptyWithOperation, 2);
        }
        Context context3 = getContext();
        if (context3 != null) {
            this.mDataSyncReceived = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.heytap.health.action_sync");
            intentFilter.addAction("com.heytap.health.action_data_refresh");
            orf.a(context3, this.mReceiver, intentFilter, 4);
        }
        m2().D().observe(requireActivity(), new f(new Function1() { // from class: com.oplus.aiunit.vision.jmk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordListFragment.t2(this.i, (eek) obj);
            }
        }));
        m2().x().observe(requireActivity(), new f(new Function1() { // from class: com.oplus.aiunit.vision.umk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordListFragment.w2(this.i, (RecordStatisticsBean) obj);
            }
        }));
        m2().K(this.mSportMode, this.mDefaultLoadDateTime);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        if (bt.j().b(SportRecordsStatisticsActivity.class)) {
            f2b.c("SportRecordListFragment", "checkActivity() : true SportRecordsStatisticsActivity");
            this.showStatClickItem = false;
        }
        if (view != null) {
            MultiStateLayout multiStateLayout = (MultiStateLayout) view.findViewById(com.heytap.health.ui.R$id.mstate);
            this.mStateLayout = multiStateLayout;
            if (multiStateLayout != null) {
                multiStateLayout.m(new d());
            }
            View.inflate(view.getContext(), com.heytap.sports.R$layout.sports_activity_record_details_compose_common_root, this.mStateLayout);
            MultiStateLayout multiStateLayout2 = this.mStateLayout;
            Intrinsics.checkNotNull(multiStateLayout2);
            ComposeView composeView = (ComposeView) multiStateLayout2.findViewById(R$id.compose_view);
            this.composeContentView = composeView;
            if (composeView != null) {
                composeView.setFocusable(false);
            }
            ComposeView composeView2 = this.composeContentView;
            if (composeView2 != null) {
                composeView2.setContent(ComposableLambdaKt.composableLambdaInstance(-1969825067, true, new Function2() { // from class: com.oplus.aiunit.vision.zmk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordListFragment.x2(this.i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }));
            }
        }
        Y1().u().observe(this, new f(new Function1() { // from class: com.oplus.aiunit.vision.ank
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordListFragment.z2(this.i, (CalendarPanelViewModel.DateSelectedData) obj);
            }
        }));
    }

    public final SportRecordListViewModel m2() {
        return (SportRecordListViewModel) this.mFragmentViewModel.getValue();
    }

    @Nullable
    /* renamed from: n2, reason: from getter */
    public final LazyListState getRecordsListState() {
        return this.recordsListState;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Context context;
        if (this.mDataSyncReceived && getContext() != null && (context = getContext()) != null) {
            context.unregisterReceiver(this.mReceiver);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        Y2(!this.allRecordsData.getValue().isEmpty());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String string;
        super.onResume();
        pqc.a aVarA = pqc.d().a("moduleid", -1);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("sport_mode_name")) != null) {
            f2b.c("SportRecordListFragment", "report page show:" + string);
            aVarA.a("element", string);
        }
        aVarA.b();
    }

    public final SportStatisticsViewModel p2() {
        return (SportStatisticsViewModel) this.statVM.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void q1(@NotNull final Function0<Float> offsetProvider, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(offsetProvider, "offsetProvider");
        Composer composerStartRestartGroup = composer.startRestartGroup(353184412);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(353184412, i2, -1, "com.heytap.sports.record.list.SportRecordListFragment.TopOffsetBgBox (SportRecordListFragment.kt:295)");
            }
            float fMo301toDpu2uoSUM = ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo301toDpu2uoSUM(offsetProvider.invoke().floatValue());
            f2b.c("SportRecordListFragment", "SportRecordsList() : TopOffsetBgBox offset = " + Dp.m4381toStringimpl(fMo301toDpu2uoSUM));
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fMo301toDpu2uoSUM), ColorResources_androidKt.colorResource(R$color.sports_his_list_head_bg, composerStartRestartGroup, 0), null, 2, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lmk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordListFragment.r1(this.i, offsetProvider, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void s2() {
        this.loadFinish.setValue(Boolean.TRUE);
    }
}
