package com.heytap.sports.record.stat;

import android.os.Bundle;
import android.text.format.DateUtils;
import android.util.Range;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.list.SportRecordListActivity;
import com.heytap.sports.record.stat.SportRecordsStatFragment;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.heytap.sports.record.stat.card.f;
import com.heytap.sports.record.stat.card.g;
import com.heytap.sports.record.stat.date.CalendarPanelFragment;
import com.heytap.sports.record.stat.p004const.SportStatDateType;
import com.heytap.sports.record.stat.vm.CalendarPanelViewModel;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oj1;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.s35;
import com.oplus.aiunit.vision.ypk;
import com.oplus.aiunit.vision.z45;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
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
import java.util.Locale;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\"*\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b&\u0010'JK\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020,0+0\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\n2\u0018\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020,0+0\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003J\u001f\u00103\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u001f\u00107\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\n2\u0006\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\u0003J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0003J\r\u0010?\u001a\u00020\u0006¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\u0004H\u0014¢\u0006\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0018\u0010I\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010CR\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010jR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001b\u0010{\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010x\u001a\u0004\b~\u0010\u007fR'\u0010\u0085\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001f\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010\u008d\u0001R\u0017\u0010\u0091\u0001\u001a\u00020M8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/heytap/sports/record/stat/SportRecordsStatFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "sportType", "", "C1", "(I)V", "Y1", "", "time", "B1", "(J)V", "Ljava/util/Calendar;", "date", "U1", "(Ljava/util/Calendar;)V", "", "isStart", "k1", "(JZ)J", "L1", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "", "Lcom/oplus/aiunit/vision/lpk;", "statDataList", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Z0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/base/view/recyclercard/a;", "b1", "(Ljava/util/List;)Lcom/heytap/health/base/view/recyclercard/a;", "", "S1", "(F)F", "Lcom/heytap/sports/record/stat/card/f;", "a1", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Ljava/util/List;)Lcom/heytap/sports/record/stat/card/f;", "Lcom/heytap/sports/record/stat/const/SportStatDateType;", "pageType", "startTime", "Lkotlin/Pair;", "", "dataList", "u1", "(Lcom/heytap/sports/record/stat/const/SportStatDateType;JLjava/util/List;)Ljava/util/List;", "A1", "z1", "plus", "c1", "(Ljava/util/Calendar;Z)Z", "X1", "endTime", "N1", "(JJ)V", Node.I_TAG, "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "X0", "h0", "()I", "n", "J", "mStartTime", "o", "mEndTime", TtmlNode.TAG_P, "Ljava/lang/Long;", "mRecordStartTime", "q", "Ljava/util/Calendar;", "mDate", "", "r", "Ljava/lang/String;", "currentYear", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/sports/record/stat/const/SportStatDateType;", "mPageType", "t", "I", "mSportMode", "u", "mDefaultTime", "Landroidx/compose/runtime/MutableState;", "v", "Landroidx/compose/runtime/MutableState;", "mGroupByIndex", "Landroidx/recyclerview/widget/RecyclerView;", "w", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "x", "Landroid/view/View;", "dateGroup", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "dateTV", "Landroid/widget/ImageView;", "z", "Landroid/widget/ImageView;", "timePreviousBT", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "timeNextBT", "Ljava/text/SimpleDateFormat;", "B", "Ljava/text/SimpleDateFormat;", "simpleDateFormat", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "C", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "D", "Lkotlin/Lazy;", "j1", "()Lcom/heytap/sports/record/stat/vm/SportStatisticsViewModel;", "mViewModel", "Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", ExifInterface.LONGITUDE_EAST, "i1", "()Lcom/heytap/sports/record/stat/vm/CalendarPanelViewModel;", "dateVM", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", UserInfo.SEX_FEMALE, "Ljava/util/Map;", "bestRunRecordMap", "G", "Ljava/util/List;", "mCardList", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "H", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "recyclerCardController", "Z", "showRecordsClickItem", "f1", "()Ljava/lang/String;", "dateKey", "L", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordsStatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,775:1\n37#2:776\n36#2,3:777\n37#2:847\n36#2,3:848\n37#2:851\n36#2,3:852\n256#3,2:780\n1869#4,2:782\n1563#4:784\n1634#4,3:785\n1617#4,9:788\n1869#4:797\n1870#4:800\n1626#4:801\n774#4:802\n865#4,2:803\n1869#4:805\n1869#4,2:806\n1870#4:808\n774#4:809\n865#4,2:810\n1563#4:812\n1634#4,3:813\n2783#4,7:816\n1491#4:823\n1516#4,3:824\n1519#4,3:834\n1252#4,4:839\n1068#4:843\n1869#4,2:844\n1056#4:846\n1#5:798\n1#5:799\n382#6,7:827\n463#6:837\n413#6:838\n*S KotlinDebug\n*F\n+ 1 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment\n*L\n186#1:776\n186#1:777,3\n714#1:847\n714#1:848,3\n715#1:851\n715#1:852,3\n227#1:780,2\n446#1:782,2\n457#1:784\n457#1:785,3\n459#1:788,9\n459#1:797\n459#1:800\n459#1:801\n492#1:802\n492#1:803,2\n494#1:805\n495#1:806,2\n494#1:808\n567#1:809\n567#1:810,2\n570#1:812\n570#1:813,3\n576#1:816,7\n578#1:823\n578#1:824,3\n578#1:834,3\n588#1:839,4\n591#1:843\n642#1:844,2\n649#1:846\n459#1:799\n578#1:827,7\n588#1:837\n588#1:838\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordsStatFragment extends BaseFragment {

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int M = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public ImageView timeNextBT;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: H, reason: from kotlin metadata */
    public RecyclerCardController recyclerCardController;

    /* renamed from: n, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: o, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Long mRecordStartTime;

    /* renamed from: q, reason: from kotlin metadata */
    public Calendar mDate;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public String currentYear;

    /* renamed from: w, reason: from kotlin metadata */
    public RecyclerView mRecyclerView;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public View dateGroup;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView dateTV;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public ImageView timePreviousBT;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public SportStatDateType mPageType = SportStatDateType.Week;

    /* renamed from: t, reason: from kotlin metadata */
    public int mSportMode = -2;

    /* renamed from: u, reason: from kotlin metadata */
    public long mDefaultTime = System.currentTimeMillis();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public MutableState<Integer> mGroupByIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy,M,d", Locale.getDefault());

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatFragment.v1(this.i);
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy dateVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gok
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportRecordsStatFragment.e1(this.i);
        }
    });

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, TrackMetadataStat> bestRunRecordMap = new HashMap();

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public List<? extends com.heytap.health.base.view.recyclercard.a> mCardList = CollectionsKt.emptyList();

    /* renamed from: I, reason: from kotlin metadata */
    public boolean showRecordsClickItem = true;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/record/stat/SportRecordsStatFragment$a;", "", "<init>", "()V", "", "sportType", "Lcom/heytap/sports/record/stat/const/SportStatDateType;", "page", "", "dateTime", "groupByIndex", "Lcom/heytap/sports/record/stat/SportRecordsStatFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/sports/record/stat/const/SportStatDateType;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/heytap/sports/record/stat/SportRecordsStatFragment;", "", "TAG", "Ljava/lang/String;", "CALENDAR_FRG_TAG", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportRecordsStatFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,775:1\n1#2:776\n*E\n"})
    /* renamed from: com.heytap.sports.record.stat.SportRecordsStatFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportRecordsStatFragment a(int sportType, @NotNull SportStatDateType page, @Nullable Long dateTime, @Nullable Integer groupByIndex) {
            Intrinsics.checkNotNullParameter(page, "page");
            SportRecordsStatFragment sportRecordsStatFragment = new SportRecordsStatFragment();
            Bundle bundle = new Bundle();
            sportRecordsStatFragment.setArguments(bundle);
            bundle.putInt("sportType", sportType);
            bundle.putSerializable("pageType", page);
            if (dateTime != null) {
                bundle.putLong("defaultTime", dateTime.longValue());
            }
            if (groupByIndex != null) {
                bundle.putInt("defaultGroupByIndex", groupByIndex.intValue());
            }
            return sportRecordsStatFragment;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportStatDateType.values().length];
            try {
                iArr[SportStatDateType.Year.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportStatDateType.Month.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportStatDateType.Week.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportStatDateType.Total.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment\n*L\n1#1,328:1\n592#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t2).getFirst(), (Long) ((Pair) t).getFirst());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportRecordsStatFragment.kt\ncom/heytap/sports/record/stat/SportRecordsStatFragment\n*L\n1#1,328:1\n650#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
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

    private final void R1() {
        pqc.d().a("moduleid", 3).a("position1", 3).a("position2", -1).b();
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(this.mStartTime), ZoneId.systemDefault()).toLocalDate();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.calendarDialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment);
            cOUIBottomSheetDialogFragment.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
        this.calendarDialogFragment = cOUIBottomSheetDialogFragment2;
        Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment2);
        cOUIBottomSheetDialogFragment2.setMainPanelFragment(new CalendarPanelFragment(this.mSportMode, localDate, this.mRecordStartTime, true, f1()));
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.calendarDialogFragment;
        Intrinsics.checkNotNull(cOUIBottomSheetDialogFragment3);
        cOUIBottomSheetDialogFragment3.show(getParentFragmentManager(), "calendar_frg_tag");
    }

    private final void Y1(int sportType) {
        if (ml0.o(getContext())) {
            View view = this.dateGroup;
            if (view != null) {
                view.setBackgroundColor(requireContext().getColor(R$color.lib_base_card_white_bg));
            }
        } else if (sportType == -2) {
            View view2 = this.dateGroup;
            if (view2 != null) {
                view2.setBackgroundColor(-1);
            }
        } else {
            View view3 = this.dateGroup;
            if (view3 != null) {
                view3.setBackgroundColor(0);
            }
        }
        View viewG0 = g0(R$id.vp_line);
        if (viewG0 != null) {
            viewG0.setVisibility(sportType != -2 ? 0 : 8);
        }
    }

    public static final CalendarPanelViewModel e1(SportRecordsStatFragment sportRecordsStatFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportRecordsStatFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        CalendarPanelViewModel calendarPanelViewModel = (CalendarPanelViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CalendarPanelViewModel.class);
        calendarPanelViewModel.p(sportRecordsStatFragment.f1(), new SportRecordsStatFragment$dateVM$2$1$1(sportRecordsStatFragment, null));
        return calendarPanelViewModel;
    }

    private final String f1() {
        return "RecordStat" + this.mPageType + this.mSportMode;
    }

    private final CalendarPanelViewModel i1() {
        return (CalendarPanelViewModel) this.dateVM.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SportStatisticsViewModel j1() {
        return (SportStatisticsViewModel) this.mViewModel.getValue();
    }

    public static final Unit n1(SportRecordsStatFragment sportRecordsStatFragment, Integer num) {
        f2b.c("SportRecordsStatFragment", "sportModeChangeLiveDate change pageType:" + sportRecordsStatFragment.mPageType + "; sportType:" + num + Consistents.SPLIT_DOS);
        Intrinsics.checkNotNull(num);
        sportRecordsStatFragment.C1(num.intValue());
        return Unit.INSTANCE;
    }

    public static final void o1(SportRecordsStatFragment sportRecordsStatFragment, View view) {
        sportRecordsStatFragment.A1();
    }

    public static final void q1(SportRecordsStatFragment sportRecordsStatFragment, View view) {
        sportRecordsStatFragment.z1();
    }

    public static final void r1(SportRecordsStatFragment sportRecordsStatFragment, View view) {
        sportRecordsStatFragment.R1();
    }

    public static final void s1(SportRecordsStatFragment sportRecordsStatFragment, View view) {
        sportRecordsStatFragment.R1();
    }

    public static final Unit t1(SportRecordsStatFragment sportRecordsStatFragment, CalendarPanelViewModel.DateSelectedData dateSelectedData) {
        f2b.o("SportRecordsStatFragment", "calendarPanelViewModel click:" + dateSelectedData + " ?= " + sportRecordsStatFragment.f1());
        if (!Intrinsics.areEqual(dateSelectedData.getKey(), sportRecordsStatFragment.f1())) {
            return Unit.INSTANCE;
        }
        sportRecordsStatFragment.B1(dateSelectedData.getDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        Fragment fragmentFindFragmentByTag = sportRecordsStatFragment.getParentFragmentManager().findFragmentByTag("calendar_frg_tag");
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = fragmentFindFragmentByTag instanceof COUIBottomSheetDialogFragment ? (COUIBottomSheetDialogFragment) fragmentFindFragmentByTag : null;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final SportStatisticsViewModel v1(SportRecordsStatFragment sportRecordsStatFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportRecordsStatFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportStatisticsViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportStatisticsViewModel.class);
    }

    public final void A1() {
        Calendar calendar = this.mDate;
        Calendar calendar2 = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar = null;
        }
        if (c1(calendar, false)) {
            Calendar calendar3 = this.mDate;
            if (calendar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDate");
                calendar3 = null;
            }
            U1(calendar3);
            L1();
            pqc.a aVarA = pqc.a().a("moduleid", 4).a("position1", 1);
            Calendar calendar4 = this.mDate;
            if (calendar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDate");
            } else {
                calendar2 = calendar4;
            }
            aVarA.a("element", calendar2.toString()).b();
        }
    }

    public final void B1(long time) {
        pqc.d().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", Long.valueOf(time)).b();
        Calendar calendar = this.mDate;
        Calendar calendar2 = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar = null;
        }
        calendar.setTimeInMillis(time);
        Calendar calendar3 = this.mDate;
        if (calendar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar3 = null;
        }
        f2b.c("SportRecordsStatFragment", "onDateTimeChange() date:" + calendar3);
        long j = this.mStartTime;
        Calendar calendar4 = this.mDate;
        if (calendar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
        } else {
            calendar2 = calendar4;
        }
        U1(calendar2);
        if (j != this.mStartTime) {
            L1();
        }
    }

    public final void C1(int sportType) {
        f2b.c("SportRecordsStatFragment", "onSportTypeChange() pageType:" + this.mPageType + "; sportType:" + sportType + "; curSportType:" + this.mSportMode);
        if (this.mSportMode == sportType) {
            return;
        }
        this.mSportMode = sportType;
        RecyclerCardController recyclerCardController = null;
        i1().p(f1(), new SportRecordsStatFragment$onSportTypeChange$1(this, null));
        this.mRecordStartTime = null;
        RecyclerCardController recyclerCardController2 = this.recyclerCardController;
        if (recyclerCardController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerCardController");
        } else {
            recyclerCardController = recyclerCardController2;
        }
        recyclerCardController.l().scrollToPosition(0);
        L1();
        Y1(sportType);
    }

    public final void L1() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SportRecordsStatFragment$pullStatistics$1(this, null), 3, null);
    }

    public final void N1(long startTime, long endTime) {
        String strD;
        String str = this.simpleDateFormat.format(Long.valueOf(startTime));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]);
        String str2 = this.simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String[] strArr2 = (String[]) StringsKt.split$default((CharSequence) str2, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]);
        int i = b.$EnumSwitchMapping$0[this.mPageType.ordinal()];
        if (i == 1) {
            strD = op9.d(startTime, "yyyy");
        } else if (i != 2) {
            if (i == 3) {
                int i2 = Intrinsics.areEqual(strArr2[0], strArr[0]) ? 8 : 4;
                strD = (DateUtils.formatDateTime(getContext(), startTime, i2) + "-") + DateUtils.formatDateTime(getContext(), endTime, i2);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                Long l = this.mRecordStartTime;
                if (l != null) {
                    Intrinsics.checkNotNull(l);
                    strD = op9.d(l.longValue(), "yyyy");
                    String strD2 = op9.d(System.currentTimeMillis(), "yyyy");
                    if (!Intrinsics.areEqual(strD, strD2)) {
                        strD = strD + " - " + strD2;
                    }
                } else {
                    strD = "";
                }
            }
        } else {
            strD = DateUtils.formatDateTime(getContext(), startTime, 36);
        }
        if (strD != null) {
            TextView textView = this.dateTV;
            Intrinsics.checkNotNull(textView);
            textView.setText(strD);
        }
    }

    public final float S1(float f) {
        return new BigDecimal(String.valueOf(f)).setScale(2, RoundingMode.HALF_UP).floatValue();
    }

    public final void U1(Calendar date) {
        this.mStartTime = k1(date.getTimeInMillis(), true);
        this.mEndTime = k1(date.getTimeInMillis(), false);
    }

    public final void X0() {
        for (com.heytap.health.base.view.recyclercard.a aVar : this.mCardList) {
            SportStatDataCard sportStatDataCard = aVar instanceof SportStatDataCard ? (SportStatDataCard) aVar : null;
            if (sportStatDataCard != null) {
                sportStatDataCard.u();
            }
        }
    }

    public final void X1() {
        pqc.a().a("moduleid", 2).b();
        if (this.mPageType == SportStatDateType.Total) {
            ImageView imageView = this.timePreviousBT;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(4);
            ImageView imageView2 = this.timeNextBT;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setVisibility(4);
            return;
        }
        ImageView imageView3 = this.timePreviousBT;
        Intrinsics.checkNotNull(imageView3);
        long j = this.mStartTime;
        Long l = this.mRecordStartTime;
        imageView3.setVisibility(j <= (l != null ? l.longValue() : 0L) ? 4 : 0);
        ImageView imageView4 = this.timeNextBT;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setVisibility(System.currentTimeMillis() > this.mEndTime ? 0 : 4);
    }

    public final List<SportStatDataCard> Z0(SportStatDataCard.Style style, List<SportStatCardBean> statDataList) {
        SportStatCardBean sportStatCardBean;
        Object next;
        List list = MapsKt.toList(ypk.b(this.mSportMode).a());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) ((Pair) it.next()).getFirst()).intValue()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            SportStatDataCard bVar = null;
            if (statDataList != null) {
                Iterator<T> it3 = statDataList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (((SportStatCardBean) next).getCardType() == iIntValue) {
                        }
                    } else {
                        next = null;
                    }
                }
                sportStatCardBean = (SportStatCardBean) next;
            } else {
                sportStatCardBean = null;
            }
            if (sportStatCardBean == null) {
                sportStatCardBean = new SportStatCardBean(this.mSportMode, iIntValue, this.mStartTime, CollectionsKt.emptyList(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, null, 96, null);
            }
            sportStatCardBean.h(u1(this.mPageType, sportStatCardBean.getStartTime(), sportStatCardBean.b()));
            switch (iIntValue) {
                case 600020:
                    bVar = new com.heytap.sports.record.stat.card.b(style, sportStatCardBean);
                    break;
                case 600025:
                    bVar = new com.heytap.sports.record.stat.card.c(style, sportStatCardBean);
                    break;
                case 600027:
                    bVar = new com.heytap.sports.record.stat.card.a(style, sportStatCardBean);
                    break;
                case 600028:
                    bVar = new com.heytap.sports.record.stat.card.d(style, sportStatCardBean);
                    break;
                case 600030:
                    bVar = new com.heytap.sports.record.stat.card.e(style, sportStatCardBean);
                    break;
                case 600032:
                    bVar = new g(style, sportStatCardBean);
                    break;
            }
            if (bVar != null) {
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    public final f a1(SportStatDataCard.Style style, List<SportStatCardBean> statDataList) {
        long jA;
        if (statDataList == null) {
            return new f(style, new SportStatCardBean(this.mSportMode, 600008, this.mStartTime, CollectionsKt.emptyList(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, null, 96, null));
        }
        ArrayList<SportStatCardBean> arrayList = new ArrayList();
        for (Object obj : statDataList) {
            SportStatCardBean sportStatCardBean = (SportStatCardBean) obj;
            if (sportStatCardBean.getCardType() == 600008 || sportStatCardBean.getCardType() == 600009) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        double dDoubleValue = 0.0d;
        for (SportStatCardBean sportStatCardBean2 : arrayList) {
            if (sportStatCardBean2.getLastTotalValue() != null) {
                dDoubleValue += sportStatCardBean2.getLastTotalValue().doubleValue();
            }
            arrayList2.add(sportStatCardBean2.b());
        }
        Iterator it = arrayList2.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = CollectionsKt.plus((Collection) next, (Iterable) it.next());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : (Iterable) next) {
            LocalDate localDateT = z45.t(((Number) ((Pair) obj2).getFirst()).longValue());
            int i = b.$EnumSwitchMapping$0[this.mPageType.ordinal()];
            if (i == 1) {
                LocalDateTime localDateTimeAtStartOfDay = localDateT.withDayOfMonth(1).atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
                jA = s35.a(localDateTimeAtStartOfDay);
            } else if (i == 2) {
                LocalDateTime localDateTimeAtStartOfDay2 = localDateT.atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
                jA = s35.a(localDateTimeAtStartOfDay2);
            } else if (i != 3) {
                LocalDateTime localDateTimeAtStartOfDay3 = localDateT.withDayOfYear(1).atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay3, "atStartOfDay(...)");
                jA = s35.a(localDateTimeAtStartOfDay3);
            } else {
                LocalDateTime localDateTimeAtStartOfDay4 = localDateT.atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay4, "atStartOfDay(...)");
                jA = s35.a(localDateTimeAtStartOfDay4);
            }
            Long lValueOf = Long.valueOf(jA);
            Object arrayList3 = linkedHashMap.get(lValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList3);
            }
            ((List) arrayList3).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it2 = ((Iterable) entry.getValue()).iterator();
            double dDoubleValue2 = 0.0d;
            while (it2.hasNext()) {
                dDoubleValue2 += ((Number) ((Pair) it2.next()).getSecond()).doubleValue();
            }
            linkedHashMap2.put(key, Double.valueOf(dDoubleValue2));
        }
        SportStatCardBean sportStatCardBean3 = new SportStatCardBean(this.mSportMode, 600008, this.mStartTime, CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap2), new c()), Double.valueOf(dDoubleValue), null, null, 96, null);
        sportStatCardBean3.h(u1(this.mPageType, sportStatCardBean3.getStartTime(), sportStatCardBean3.b()));
        return new f(style, sportStatCardBean3);
    }

    public final com.heytap.health.base.view.recyclercard.a b1(List<SportStatCardBean> statDataList) {
        oj1.Data data = new oj1.Data(0, null, null, 7, null);
        if (statDataList == null) {
            return new oj1(data);
        }
        f2b.c("SportRecordsStatFragment", "createBattingDistributionCard() statDataList:" + statDataList);
        ArrayList<SportStatCardBean> arrayList = new ArrayList();
        for (Object obj : statDataList) {
            SportStatCardBean sportStatCardBean = (SportStatCardBean) obj;
            if (sportStatCardBean.getCardType() == 600008 || sportStatCardBean.getCardType() == 600009 || sportStatCardBean.getCardType() == 600006 || sportStatCardBean.getCardType() == 600007) {
                arrayList.add(obj);
            }
        }
        int iDoubleValue = 0;
        int iDoubleValue2 = 0;
        int iDoubleValue3 = 0;
        int iDoubleValue4 = 0;
        for (SportStatCardBean sportStatCardBean2 : arrayList) {
            Iterator<T> it = sportStatCardBean2.b().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                switch (sportStatCardBean2.getCardType()) {
                    case 600006:
                        iDoubleValue3 += (int) ((Number) pair.getSecond()).doubleValue();
                        break;
                    case 600007:
                        iDoubleValue4 += (int) ((Number) pair.getSecond()).doubleValue();
                        break;
                    case 600008:
                        iDoubleValue += (int) ((Number) pair.getSecond()).doubleValue();
                        break;
                    case 600009:
                        iDoubleValue2 += (int) ((Number) pair.getSecond()).doubleValue();
                        break;
                }
            }
        }
        int i = iDoubleValue + iDoubleValue2;
        int iCoerceAtLeast = RangesKt.coerceAtLeast((i - iDoubleValue3) - iDoubleValue4, 0);
        data.d(i);
        float fS1 = S1(iDoubleValue / RangesKt.coerceAtLeast(i, 1));
        float f = 1;
        data.e(CollectionsKt.listOf((Object[]) new oj1.DataItem[]{new oj1.DataItem(R$string.sports_badminton_zs, iDoubleValue, fS1, 0, 8, null), new oj1.DataItem(R$string.sports_badminton_fs, iDoubleValue2, f - fS1, 0, 8, null)}));
        float fS12 = S1(iDoubleValue3 / RangesKt.coerceAtLeast(i, 1));
        float fS13 = S1(iDoubleValue4 / RangesKt.coerceAtLeast(i, 1));
        data.f(CollectionsKt.listOf((Object[]) new oj1.DataItem[]{new oj1.DataItem(R$string.sports_badminton_ssq, iDoubleValue3, fS12, 0, 8, null), new oj1.DataItem(R$string.sports_badminton_xsq, iDoubleValue4, fS13, 0, 8, null), new oj1.DataItem(R$string.sports_index_statistics_other, iCoerceAtLeast, f - (fS12 + fS13), 0, 8, null)}));
        return new oj1(data);
    }

    public final boolean c1(Calendar date, boolean plus) {
        int i;
        int i2 = b.$EnumSwitchMapping$0[this.mPageType.ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 != 2) {
                i = 3;
                if (i2 != 3) {
                    return false;
                }
            }
        } else {
            i = 1;
        }
        date.add(i, plus ? 1 : -1);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fragment_sport_records_statistics;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.c("SportRecordsStatFragment", "initData()");
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        this.mDate = calendar;
        Calendar calendar2 = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar = null;
        }
        calendar.setTimeInMillis(this.mDefaultTime);
        SimpleDateFormat simpleDateFormat = this.simpleDateFormat;
        Calendar calendar3 = this.mDate;
        if (calendar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar3 = null;
        }
        String str = simpleDateFormat.format(Long.valueOf(calendar3.getTimeInMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.currentYear = ((String[]) StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
        j1().y().observe(this, new e(new Function1() { // from class: com.oplus.aiunit.vision.znk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordsStatFragment.n1(this.i, (Integer) obj);
            }
        }));
        Calendar calendar4 = this.mDate;
        if (calendar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
        } else {
            calendar2 = calendar4;
        }
        U1(calendar2);
        L1();
        Y1(this.mSportMode);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (bt.j().b(SportRecordListActivity.class)) {
            f2b.c("SportRecordsStatFragment", "checkActivity() : true SportRecordListActivity");
            this.showRecordsClickItem = false;
        }
        if (getArguments() != null) {
            this.mSportMode = requireArguments().getInt("sportType");
            Serializable serializable = requireArguments().getSerializable("pageType");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.heytap.sports.record.stat.const.SportStatDateType");
            this.mPageType = (SportStatDateType) serializable;
            this.mDefaultTime = requireArguments().getLong("defaultTime", this.mDefaultTime);
            this.mGroupByIndex.setValue(Integer.valueOf(requireArguments().getInt("defaultGroupByIndex", 0)));
        }
        View viewG0 = g0(R$id.data_list);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.mRecyclerView = (RecyclerView) viewG0;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.getRecycledViewPool().setMaxRecycledViews(1, 0);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView4 = null;
        }
        this.recyclerCardController = new RecyclerCardController(fragmentActivityRequireActivity, recyclerView4);
        this.timePreviousBT = (ImageView) g0(R$id.left_arrow_bt);
        this.timeNextBT = (ImageView) g0(R$id.right_arrow_bt);
        this.dateGroup = g0(R$id.date_group);
        this.dateTV = (TextView) g0(R$id.date_tv);
        View viewG02 = g0(R$id.iv_down);
        if (this.mPageType == SportStatDateType.Total) {
            ImageView imageView = this.timePreviousBT;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            ImageView imageView2 = this.timeNextBT;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            if (viewG02 != null) {
                viewG02.setVisibility(4);
            }
        } else {
            ImageView imageView3 = this.timePreviousBT;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aok
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SportRecordsStatFragment.o1(this.i, view2);
                    }
                });
            }
            ImageView imageView4 = this.timeNextBT;
            if (imageView4 != null) {
                imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bok
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SportRecordsStatFragment.q1(this.i, view2);
                    }
                });
            }
            TextView textView = this.dateTV;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cok
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SportRecordsStatFragment.r1(this.i, view2);
                    }
                });
            }
            viewG02.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dok
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportRecordsStatFragment.s1(this.i, view2);
                }
            });
        }
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) g0(R$id.vp_line);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        RecyclerView recyclerView5 = this.mRecyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView5 = null;
        }
        commonScrollTopLineView.n(fragmentActivityRequireActivity2, recyclerView5);
        rlo.d(this, this.dateGroup);
        RecyclerView recyclerView6 = this.mRecyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView2 = recyclerView6;
        }
        rlo.d(this, recyclerView2);
        i1().u().observe(this, new e(new Function1() { // from class: com.oplus.aiunit.vision.eok
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordsStatFragment.t1(this.i, (CalendarPanelViewModel.DateSelectedData) obj);
            }
        }));
    }

    public final long k1(long time, boolean isStart) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        int i = b.$EnumSwitchMapping$0[this.mPageType.ordinal()];
        if (i == 1) {
            calendar.set(2, 0);
            calendar.set(5, 1);
            if (isStart) {
                return calendar.getTimeInMillis();
            }
            calendar.add(1, 1);
            return calendar.getTimeInMillis() - 1;
        }
        if (i == 2) {
            calendar.set(5, 1);
            if (isStart) {
                return calendar.getTimeInMillis();
            }
            calendar.add(2, 1);
            return calendar.getTimeInMillis() - 1;
        }
        if (i == 3) {
            if (calendar.get(7) == 1) {
                calendar.add(7, -1);
            }
            calendar.set(7, 2);
            return calendar.getTimeInMillis() + (isStart ? 0 : 604799999);
        }
        if (!isStart) {
            LocalDate localDateWithDayOfYear = LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).toLocalDate().plusYears(1L).withDayOfYear(1);
            Intrinsics.checkNotNullExpressionValue(localDateWithDayOfYear, "withDayOfYear(...)");
            return z45.n(localDateWithDayOfYear) - 1;
        }
        Long l = this.mRecordStartTime;
        LocalDate localDateWithDayOfYear2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(l != null ? l.longValue() : SlicePageUtil.CHART_DETAILS_START_TIME), ZoneId.systemDefault()).toLocalDate().withDayOfYear(1);
        Intrinsics.checkNotNullExpressionValue(localDateWithDayOfYear2, "withDayOfYear(...)");
        return z45.n(localDateWithDayOfYear2);
    }

    public final List<Pair<Long, Double>> u1(SportStatDateType pageType, long startTime, List<Pair<Long, Double>> dataList) {
        Object next;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(k1(startTime, true)), ZoneId.systemDefault());
        long jK1 = k1(startTime, false);
        ArrayList<Range> arrayList = new ArrayList();
        while (true) {
            Intrinsics.checkNotNull(localDateTimeOfInstant);
            if (s35.a(localDateTimeOfInstant) >= jK1) {
                break;
            }
            int i = b.$EnumSwitchMapping$0[pageType.ordinal()];
            LocalDateTime localDateTimePlusDays = i != 1 ? (i == 2 || i == 3) ? localDateTimeOfInstant.plusDays(1L) : localDateTimeOfInstant.plusYears(1L) : localDateTimeOfInstant.plusMonths(1L);
            Intrinsics.checkNotNull(localDateTimeOfInstant);
            Long lValueOf = Long.valueOf(s35.a(localDateTimeOfInstant));
            Intrinsics.checkNotNull(localDateTimePlusDays);
            arrayList.add(new Range(lValueOf, Long.valueOf(s35.a(localDateTimePlusDays) - 1)));
            localDateTimeOfInstant = localDateTimePlusDays;
        }
        f2b.c("SportRecordsStatFragment", "insertEmptyData() pageType:" + pageType + "; timeList Size=" + arrayList.size());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(dataList);
        for (Range range : arrayList) {
            Iterator<T> it = dataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (range.contains((Range) ((Pair) next).getFirst())) {
                    break;
                }
            }
            if (next == null) {
                arrayList2.add(TuplesKt.to(range.getLower(), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)));
            }
        }
        f2b.c("SportRecordsStatFragment", "insertEmptyData() pageType:" + pageType + "; newList Size=" + arrayList2.size());
        return CollectionsKt.sortedWith(arrayList2, new d());
    }

    public final void z1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = this.mDate;
        Calendar calendar2 = null;
        if (calendar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDate");
            calendar = null;
        }
        if (jCurrentTimeMillis > k1(calendar.getTimeInMillis(), false)) {
            Calendar calendar3 = this.mDate;
            if (calendar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDate");
                calendar3 = null;
            }
            if (c1(calendar3, true)) {
                Calendar calendar4 = this.mDate;
                if (calendar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDate");
                    calendar4 = null;
                }
                U1(calendar4);
                L1();
                pqc.a aVarA = pqc.a().a("moduleid", 4).a("position1", 2);
                Calendar calendar5 = this.mDate;
                if (calendar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDate");
                } else {
                    calendar2 = calendar5;
                }
                aVarA.a("element", calendar2.getTime()).b();
            }
        }
    }
}
