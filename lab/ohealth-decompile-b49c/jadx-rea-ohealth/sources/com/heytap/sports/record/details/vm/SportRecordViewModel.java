package com.heytap.sports.record.details.vm;

import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.gymstrengthtraining.GymStrengthTrainingExtra;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.workout.WorkoutProto$MODIFY_SOURCE_LOAD;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_algo;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_cell;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_res;
import com.heytap.sports.record.details.bean.RunningPostureVideoEntity;
import com.heytap.sports.record.details.model.SportRecordRepository;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.ExerciseIntensityRecordState;
import com.oplus.aiunit.vision.SegmentItem;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.ynk;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0089\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0013\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\n\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u0017*\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u0017*\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00100\u00172\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010\u001e\u001a\u00020\r2$\u0010\u001d\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160\u00150\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*J5\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0.2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010-\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0.¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040.¢\u0006\u0004\b3\u00102J\u0013\u00105\u001a\b\u0012\u0004\u0012\u00020\u000404¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\b\u0012\u0004\u0012\u0002070.¢\u0006\u0004\b8\u00102J\u001b\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00040.2\u0006\u00109\u001a\u00020 ¢\u0006\u0004\b:\u0010;J\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0.¢\u0006\u0004\b=\u00102J\r\u0010>\u001a\u00020\u0006¢\u0006\u0004\b>\u0010?J\u0013\u0010@\u001a\b\u0012\u0004\u0012\u0002070.¢\u0006\u0004\b@\u00102J'\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0.2\u0006\u0010B\u001a\u00020A2\b\u0010,\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\r¢\u0006\u0004\bF\u0010\u0003J\r\u0010G\u001a\u00020\r¢\u0006\u0004\bG\u0010\u0003J\u0017\u0010H\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bH\u0010IJ\u001d\u0010K\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0006\u0010J\u001a\u00020\u000b¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020%2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\bM\u0010'J\u0018\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\"H\u0086@¢\u0006\u0004\bO\u0010PJ\u0018\u0010Q\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\"H\u0086@¢\u0006\u0004\bQ\u0010PR\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00040.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010SR\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010SR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u0002070.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010SR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010SR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00040\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R#\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u00160`8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00040g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040g8\u0006¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bn\u0010kR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00040g8\u0006¢\u0006\f\n\u0004\bp\u0010i\u001a\u0004\bq\u0010kR\u001f\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0`8\u0006¢\u0006\f\n\u0004\bs\u0010c\u001a\u0004\bt\u0010eR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020%0`8\u0006¢\u0006\f\n\u0004\bv\u0010c\u001a\u0004\bw\u0010eR%\u0010}\u001a\u0010\u0012\f\u0012\n z*\u0004\u0018\u00010y0y0.8\u0006¢\u0006\f\n\u0004\b{\u0010S\u001a\u0004\b|\u00102R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R9\u0010\u0085\u0001\u001a!\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020\u0004\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010\u00160\u00160\u00150`8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010c\u001a\u0005\b\u0084\u0001\u0010eR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "resId", "", "S", "(I)Ljava/lang/String;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "isMale", "", "c0", "(Landroidx/appcompat/app/AppCompatActivity;Z)V", "", "urlList", "Landroid/app/Activity;", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "", "H", "(Ljava/util/Map;)Ljava/util/Map;", "sportMode", UserInfo.SEX_FEMALE, "(Ljava/util/Map;I)Ljava/util/Map;", "segmentDetails", "D", "(Ljava/util/Map;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "record", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/databaseengine/model/OneTimeSport;)Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", "Lcom/oplus/aiunit/vision/g47;", "B", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Lcom/oplus/aiunit/vision/g47;", "Lcom/heytap/databaseengine/model/RunExtra;", "b0", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Lcom/heytap/databaseengine/model/RunExtra;", "isNewRecord", "clientDataId", "default", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(ZLjava/lang/String;Lcom/heytap/databaseengine/model/OneTimeSport;)Landroidx/lifecycle/MutableLiveData;", "P", "()Landroidx/lifecycle/MutableLiveData;", "U", "Landroidx/lifecycle/LiveData;", "M", "()Landroidx/lifecycle/LiveData;", "Lcom/heytap/databaseengine/model/UserInfo;", "Q", "oneTimeSport", "I", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/account/AccountUserInfo;", "K", "X", "()Ljava/lang/String;", "Y", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/heytap/databaseengine/model/PhysicalFitness;", "R", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;)Landroidx/lifecycle/MutableLiveData;", "a0", "e0", "C", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "isThirdPartyTaycanRecord", "d0", "(Lcom/heytap/databaseengine/model/OneTimeSport;Z)V", "h0", "data", "f0", "(Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g0", "j", "Landroidx/lifecycle/MutableLiveData;", "k", "result", CmcdData.STREAM_TYPE_LIVE, "physicalMutableLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "userInfo", "n", "sportPermissionLiveData", "Lcom/heytap/health/base/livedata/OLiveData;", "o", "Lcom/heytap/health/base/livedata/OLiveData;", "sportCardClickLiveData", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/record/details/bean/RunningPostureVideoEntity;", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "Z", "()Landroidx/compose/runtime/MutableState;", "videoEntityState", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "q", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "getSwimStrokeCountDetail", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "swimStrokeCountDetail", "r", "getSwimStrokeSpeedDetail", "swimStrokeSpeedDetail", CmcdData.STREAMING_FORMAT_SS, "getSwimSwolfDetail", "swimSwolfDetail", "t", "N", "exerciseIntensity", "u", UserInfo.SEX_OTHER, "exerciseIntensityRecordState", "", "kotlin.jvm.PlatformType", "v", "L", "advancedPages", "Lcom/heytap/sports/record/details/model/SportRecordRepository;", "w", "Lcom/heytap/sports/record/details/model/SportRecordRepository;", "sportRecordRepository", "Lcom/oplus/aiunit/vision/ryh;", "x", ExifInterface.GPS_DIRECTION_TRUE, "segmentState", "y", "Ljava/util/List;", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,709:1\n1869#2,2:710\n1#3:712\n*S KotlinDebug\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel\n*L\n493#1:710,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<OneTimeSport> oneTimeSport = new MutableLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> result = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<PhysicalFitness> physicalMutableLiveData = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<UserInfo> userInfo = new MutableLiveData<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> sportPermissionLiveData = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Integer> sportCardClickLiveData = new OLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<RunningPostureVideoEntity>> videoEntityState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<Integer> swimStrokeCountDetail = SnapshotStateKt.mutableStateListOf();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<Integer> swimStrokeSpeedDetail = SnapshotStateKt.mutableStateListOf();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<Integer> swimSwolfDetail = SnapshotStateKt.mutableStateListOf();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final MutableState<ExerciseIntensity> exerciseIntensity = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final MutableState<ExerciseIntensityRecordState> exerciseIntensityRecordState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ExerciseIntensityRecordState(null, false, false, false, 15, null), null, 2, null);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<int[]> advancedPages = new MutableLiveData<>(new int[0]);

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final SportRecordRepository sportRecordRepository = new SportRecordRepository();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Map<Integer, List<List<SegmentItem>>>> segmentState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final List<String> urlList = new ArrayList();
    public static final int A = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("SportRecordViewModel", "getPhysicalFitnessData ErrorCode : " + result.getErrorCode());
            f2b.c("SportRecordViewModel", "getPhysicalFitnessData PhysicalFitness : " + result.getObj());
            if (result.getErrorCode() == 0 && (result.getObj() instanceof List)) {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                if (!((List) obj).isEmpty()) {
                    Object obj2 = result.getObj();
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    Object obj3 = ((List) obj2).get(0);
                    if (obj3 == null ? true : obj3 instanceof PhysicalFitness) {
                        MutableLiveData mutableLiveData = SportRecordViewModel.this.physicalMutableLiveData;
                        Object obj4 = result.getObj();
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        mutableLiveData.postValue((PhysicalFitness) ((List) obj4).get(0));
                        return;
                    }
                }
            }
            SportRecordViewModel.this.physicalMutableLiveData.postValue(null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final udd<? extends Integer> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getErrorCode() == 0) {
                f2b.o("SportRecordViewModel", "get User Info Success");
                if (commonBackBean.getObj() instanceof List) {
                    Object obj = commonBackBean.getObj();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    if (!((List) obj).isEmpty()) {
                        Object obj2 = commonBackBean.getObj();
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        Object obj3 = ((List) obj2).get(0);
                        SportRecordViewModel sportRecordViewModel = SportRecordViewModel.this;
                        if (obj3 instanceof UserInfo) {
                            sportRecordViewModel.userInfo.postValue(obj3);
                        }
                    }
                }
            } else {
                f2b.g("SportRecordViewModel", "get User Info error : " + commonBackBean.getErrorCode());
            }
            return ocd.d0(0);
        }
    }

    public static final Unit G(Map map, boolean z, int i, int i2, String listKey) {
        Intrinsics.checkNotNullParameter(listKey, "listKey");
        List list = (List) map.get(listKey);
        f2b.o("SportRecordViewModel", "checkSegment(" + listKey + ") isSwim(" + z + ") list in [" + i + ".." + i2 + "]");
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((Number) list.get(i3)).intValue() > 0) {
                    list.set(i3, Integer.valueOf(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((Number) list.get(i3)).intValue(), i), i2)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ MutableLiveData W(SportRecordViewModel sportRecordViewModel, boolean z, String str, OneTimeSport oneTimeSport, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            oneTimeSport = null;
        }
        return sportRecordViewModel.V(z, str, oneTimeSport);
    }

    public final ExerciseIntensity A(OneTimeSport record) {
        String deviceUniqueId = record.getDeviceUniqueId();
        String deviceUniqueId2 = (deviceUniqueId == null || StringsKt.isBlank(deviceUniqueId)) ? "third:party:record:intensity" : record.getDeviceUniqueId();
        Intrinsics.checkNotNull(deviceUniqueId2);
        ExerciseIntensity exerciseIntensity = new ExerciseIntensity(null, deviceUniqueId2, record.getDeviceType(), 0L, Integer.valueOf(record.getSportMode()), (int) (record.getEndTimestamp() - record.getStartTimestamp()), Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), 0, 0, -1, 0, null, System.currentTimeMillis(), 0, 0, 0, 59401, null);
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        exerciseIntensity.setSsoid(ssoid);
        exerciseIntensity.setStartTimestamp(record.getStartTimestamp());
        return exerciseIntensity;
    }

    public final ExerciseIntensityRecordState B(OneTimeSport record) {
        Integer numIsThirdpartySports;
        RunExtra runExtraB0 = b0(record);
        boolean z = ynk.a.contains(Integer.valueOf(record.getSource())) || !(runExtraB0 == null || (numIsThirdpartySports = runExtraB0.isThirdpartySports()) == null || numIsThirdpartySports.intValue() != 1);
        return new ExerciseIntensityRecordState(record.getClientDataId(), System.currentTimeMillis() - record.getStartTimestamp() > 2592000000L, z, z && !ynk.b.contains(record.getDeviceType()));
    }

    public final void C(@Nullable OneTimeSport oneTimeSport) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("SprtRecordVM"), null, new SportRecordViewModel$calculateSegmentData$1(oneTimeSport, this, null), 2, null);
    }

    public final void D(Map<Integer, ? extends Map<String, ? extends List<Integer>>> segmentDetails) {
        Map<String, ? extends List<Integer>> map = segmentDetails.get(12);
        if (map == null) {
            map = segmentDetails.get(13);
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        List<Integer> list = map.get("repCount");
        if (list != null) {
            this.swimStrokeCountDetail.clear();
            this.swimStrokeCountDetail.addAll(list);
        }
        List<Integer> list2 = map.get("repSpeed");
        if (list2 != null) {
            this.swimStrokeSpeedDetail.clear();
            this.swimStrokeSpeedDetail.addAll(list2);
        }
        List<Integer> list3 = map.get("swolfValue");
        if (list3 != null) {
            this.swimSwolfDetail.clear();
            this.swimSwolfDetail.addAll(list3);
        }
    }

    public final Object E(List<String> list, Activity activity, Continuation<? super Unit> continuation) {
        f2b.o("SportRecordViewModel", "checkFileAndDownLoad() urlList size is " + list.size());
        return Unit.INSTANCE;
    }

    public final Map<String, List<Integer>> F(final Map<String, List<Integer>> map, int i) {
        final boolean zL = bfk.l(i);
        Function3 function3 = new Function3() { // from class: com.oplus.aiunit.vision.xnk
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SportRecordViewModel.G(map, zL, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
            }
        };
        if (zL) {
            function3.invoke(40, 600, RecordCombinedLineChart.KEY_PACE);
            function3.invoke(35, 540, "paceBs");
            return map;
        }
        function3.invoke(120, 3000, RecordCombinedLineChart.KEY_PACE);
        function3.invoke(180, 3600, "paceBs");
        return map;
    }

    public final Map<String, List<Integer>> H(Map<String, ? extends List<Integer>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), CollectionsKt.toMutableList((Collection) entry.getValue()));
        }
        return linkedHashMap;
    }

    @NotNull
    public final MutableLiveData<Integer> I(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.sportRecordRepository.a(oneTimeSport, this.result);
        return this.result;
    }

    @NotNull
    public final MutableLiveData<AccountUserInfo> K() {
        MutableLiveData<AccountUserInfo> mutableLiveDataM = bm.a().m();
        Intrinsics.checkNotNullExpressionValue(mutableLiveDataM, "getSignInAccount(...)");
        return mutableLiveDataM;
    }

    @NotNull
    public final MutableLiveData<int[]> L() {
        return this.advancedPages;
    }

    @NotNull
    public final LiveData<Integer> M() {
        OLiveData<Integer> oLiveData = this.sportCardClickLiveData;
        Intrinsics.checkNotNull(oLiveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
        return oLiveData;
    }

    @NotNull
    public final MutableState<ExerciseIntensity> N() {
        return this.exerciseIntensity;
    }

    @NotNull
    public final MutableState<ExerciseIntensityRecordState> O() {
        return this.exerciseIntensityRecordState;
    }

    @NotNull
    public final MutableLiveData<OneTimeSport> P() {
        return this.oneTimeSport;
    }

    @NotNull
    public final MutableLiveData<UserInfo> Q() {
        return this.userInfo;
    }

    @NotNull
    public final MutableLiveData<PhysicalFitness> R(@NotNull LifecycleOwner lifecycleOwner, @Nullable String clientDataId) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (clientDataId == null || clientDataId.length() == 0) {
            this.physicalMutableLiveData.postValue(null);
            return this.physicalMutableLiveData;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1013);
        dataReadOption.setDataId(clientDataId);
        ((wdd) SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(pz8.e("SprtRecordVM")).h0(oc0.b()).P0(kfh.a(lifecycleOwner))).d(new b());
        return this.physicalMutableLiveData;
    }

    public final String S(int resId) throws Resources.NotFoundException {
        try {
            String string = jf8.a().getResources().getString(resId);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final MutableState<Map<Integer, List<List<SegmentItem>>>> T() {
        return this.segmentState;
    }

    @NotNull
    public final MutableLiveData<Integer> U() {
        return this.sportPermissionLiveData;
    }

    @NotNull
    public final MutableLiveData<OneTimeSport> V(boolean isNewRecord, @Nullable String clientDataId, @Nullable OneTimeSport oneTimeSport) {
        f2b.o("SportRecordViewModel", "getSportRecord: isNewRecord=" + isNewRecord + " clientDataId(" + (clientDataId != null ? Integer.valueOf(clientDataId.length()) : null) + ") default(" + oneTimeSport + "!=null)");
        this.exerciseIntensity.setValue(null);
        this.exerciseIntensityRecordState.setValue(new ExerciseIntensityRecordState(null, false, false, false, 15, null));
        if (oneTimeSport != null) {
            this.exerciseIntensityRecordState.setValue(B(oneTimeSport));
            this.oneTimeSport.postValue(oneTimeSport);
        } else if (this.oneTimeSport.getValue() == null) {
            this.sportRecordRepository.b(isNewRecord, clientDataId, this.oneTimeSport);
        }
        return this.oneTimeSport;
    }

    @NotNull
    public final String X() {
        String courseName;
        String sportName;
        GymStrengthTrainingExtra gymStrengthTrainingExtra;
        String trainingTitle;
        RunExtra runExtra;
        String sportName2;
        OneTimeSport value = this.oneTimeSport.getValue();
        if (value == null) {
            return "";
        }
        SportMetaData sportMetaData = (SportMetaData) nk8.a(value.getMetaData(), SportMetaData.class);
        if (Intrinsics.areEqual(value.getDeviceType(), o56.i) && sportMetaData != null && (sportName2 = sportMetaData.getSportName()) != null && sportName2.length() > 0) {
            String sportName3 = sportMetaData.getSportName();
            Intrinsics.checkNotNullExpressionValue(sportName3, "getSportName(...)");
            return sportName3;
        }
        Integer numE = fuf.e(value.getSportMode());
        if (numE != null) {
            return S(numE.intValue());
        }
        if (value.getSportMode() == 9 || value.getSportMode() == 12) {
            if (sportMetaData == null || (courseName = sportMetaData.getCourseName()) == null || courseName.length() == 0) {
                return bfk.o(value.getSportMode()) ? S(R$string.lib_base_yoga) : "";
            }
            String courseName2 = sportMetaData.getCourseName();
            Intrinsics.checkNotNull(courseName2);
            return courseName2;
        }
        if (!bfk.b(value.getSportMode())) {
            return bfk.f(value.getSportMode()) ? (sportMetaData == null || (runExtra = (RunExtra) nk8.a(sportMetaData.getRunExtra(), RunExtra.class)) == null) ? "" : S(fuf.c(runExtra.getGameId())) : value.getSportMode() == 290 ? (sportMetaData == null || (gymStrengthTrainingExtra = sportMetaData.getGymStrengthTrainingExtra()) == null || (trainingTitle = gymStrengthTrainingExtra.getTrainingTitle()) == null) ? "" : trainingTitle : (sportMetaData == null || (sportName = sportMetaData.getSportName()) == null) ? "" : sportName;
        }
        if (sportMetaData == null || TextUtils.isEmpty(sportMetaData.getSportName())) {
            return "";
        }
        String sportName4 = sportMetaData.getSportName();
        Intrinsics.checkNotNull(sportName4);
        return sportName4;
    }

    @NotNull
    public final MutableLiveData<UserInfo> Y() {
        SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).N(new c()).h0(oc0.b()).c();
        return this.userInfo;
    }

    @NotNull
    public final MutableState<List<RunningPostureVideoEntity>> Z() {
        return this.videoEntityState;
    }

    public final void a0() {
        this.sportCardClickLiveData.postValue(100);
    }

    public final RunExtra b0(OneTimeSport record) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            TrackMetaData trackMetaData = (TrackMetaData) nk8.a(record.getMetaData(), TrackMetaData.class);
            objM4889constructorimpl = Result.m4889constructorimpl(trackMetaData != null ? trackMetaData.getRunExtra() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        if (str == null) {
            str = "";
        }
        return (RunExtra) nk8.a(str, RunExtra.class);
    }

    public final void c0(AppCompatActivity activity, boolean isMale) {
    }

    public final void d0(@NotNull OneTimeSport record, boolean isThirdPartyTaycanRecord) {
        Intrinsics.checkNotNullParameter(record, "record");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SportRecordViewModel$queryExerciseIntensity$1(this, record, isThirdPartyTaycanRecord, null), 3, null);
    }

    public final void e0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SportRecordViewModel$queryRunningPostureVideoSource$1(this, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0218, code lost:
    
        if (r1 == r2) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f0(@NotNull ExerciseIntensity exerciseIntensity, @NotNull Continuation<? super Boolean> continuation) {
        SportRecordViewModel$updateExerciseIntensity$1 sportRecordViewModel$updateExerciseIntensity$1;
        boolean z;
        ExerciseIntensity exerciseIntensity2;
        WorkoutProto$sport_record_intensity_multi_cell.Builder builder;
        MessageEvent messageEvent;
        WorkoutProto$sport_record_intensity_cell.Builder builder2;
        int i;
        WorkoutProto$sport_record_intensity_algo.Builder builder3;
        int i2;
        boolean z2;
        if (continuation instanceof SportRecordViewModel$updateExerciseIntensity$1) {
            sportRecordViewModel$updateExerciseIntensity$1 = (SportRecordViewModel$updateExerciseIntensity$1) continuation;
            int i3 = sportRecordViewModel$updateExerciseIntensity$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sportRecordViewModel$updateExerciseIntensity$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sportRecordViewModel$updateExerciseIntensity$1 = new SportRecordViewModel$updateExerciseIntensity$1(this, continuation);
            }
        }
        SportRecordViewModel$updateExerciseIntensity$1 sportRecordViewModel$updateExerciseIntensity$12 = sportRecordViewModel$updateExerciseIntensity$1;
        Object objE = sportRecordViewModel$updateExerciseIntensity$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sportRecordViewModel$updateExerciseIntensity$12.label;
        try {
        } catch (Exception e) {
            e = e;
            z = false;
        }
        if (i4 == 0) {
            ResultKt.throwOnFailure(objE);
            WorkoutProto$sport_record_intensity_multi_cell.Builder builderNewBuilder = WorkoutProto$sport_record_intensity_multi_cell.newBuilder();
            builderNewBuilder.setOperationType(0);
            WorkoutProto$sport_record_intensity_cell.Builder builderNewBuilder2 = WorkoutProto$sport_record_intensity_cell.newBuilder();
            long j = 1000;
            builderNewBuilder2.setTimestamp((int) (exerciseIntensity.getUpdateTimestamp() / j));
            builderNewBuilder2.setSource(WorkoutProto$MODIFY_SOURCE_LOAD.SOURCE_APP);
            builderNewBuilder2.setSportsStartTime((int) (exerciseIntensity.getStartTimestamp() / j));
            Integer sportMode = exerciseIntensity.getSportMode();
            builderNewBuilder2.setSportType(sportMode != null ? sportMode.intValue() : 0);
            Double value = exerciseIntensity.getValue();
            builderNewBuilder2.setUserIntensity(value != null ? (int) value.doubleValue() : 0);
            WorkoutProto$sport_record_intensity_algo.Builder builderNewBuilder3 = WorkoutProto$sport_record_intensity_algo.newBuilder();
            Integer algoResult = exerciseIntensity.getAlgoResult();
            builderNewBuilder3.setResultInfo(algoResult != null ? algoResult.intValue() : 1);
            Integer flashId = exerciseIntensity.getFlashId();
            builderNewBuilder3.setFlashId(flashId != null ? flashId.intValue() : 0);
            Integer rawExerciseIntensity = exerciseIntensity.getRawExerciseIntensity();
            builderNewBuilder3.setAlgoIntensity(rawExerciseIntensity != null ? rawExerciseIntensity.intValue() : 0);
            Integer algoExerciseLoad = exerciseIntensity.getAlgoExerciseLoad();
            builderNewBuilder3.setTrainload(algoExerciseLoad != null ? algoExerciseLoad.intValue() : 0);
            builderNewBuilder2.setAlgoInfo(builderNewBuilder3.build());
            builderNewBuilder2.setDuration(exerciseIntensity.getDuration() / 1000);
            builderNewBuilder.addData(builderNewBuilder2);
            f2b.c("SportRecordViewModel", "send to device, size:" + builderNewBuilder.getDataList().size() + ", data:" + o1e.c(builderNewBuilder.getDataList()));
            MessageEvent messageEvent2 = new MessageEvent(4, 61, builderNewBuilder.build().toByteArray());
            nn4 nn4Var = lo4.devicePrimary.callApi;
            try {
                String dataClient = exerciseIntensity.getDataClient();
                sportRecordViewModel$updateExerciseIntensity$12.L$0 = exerciseIntensity;
                try {
                    sportRecordViewModel$updateExerciseIntensity$12.L$1 = SpillingKt.nullOutSpilledVariable(builderNewBuilder);
                    sportRecordViewModel$updateExerciseIntensity$12.L$2 = SpillingKt.nullOutSpilledVariable(builderNewBuilder2);
                    sportRecordViewModel$updateExerciseIntensity$12.L$3 = SpillingKt.nullOutSpilledVariable(builderNewBuilder3);
                    sportRecordViewModel$updateExerciseIntensity$12.L$4 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                    sportRecordViewModel$updateExerciseIntensity$12.I$0 = 4;
                    sportRecordViewModel$updateExerciseIntensity$12.I$1 = 61;
                    sportRecordViewModel$updateExerciseIntensity$12.label = 1;
                    z = false;
                } catch (Exception e2) {
                    e = e2;
                    z = false;
                    f2b.o("SportRecordViewModel", "updateExerciseIntensity fail. e:" + e.getMessage());
                    return Boxing.boxBoolean(z);
                }
                try {
                    Object objB = nn4.b(nn4Var, dataClient, messageEvent2, null, 0L, 0, sportRecordViewModel$updateExerciseIntensity$12, 28, null);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    exerciseIntensity2 = exerciseIntensity;
                    builder = builderNewBuilder;
                    objE = objB;
                    messageEvent = messageEvent2;
                    builder2 = builderNewBuilder2;
                    i = 4;
                    builder3 = builderNewBuilder3;
                    i2 = 61;
                } catch (Exception e3) {
                    e = e3;
                    f2b.o("SportRecordViewModel", "updateExerciseIntensity fail. e:" + e.getMessage());
                    return Boxing.boxBoolean(z);
                }
            } catch (Exception e4) {
                e = e4;
                z = false;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
                z = false;
                z2 = true;
                if (((Boolean) objE).booleanValue()) {
                    f2b.o("SportRecordViewModel", "updateExerciseIntensity success.");
                    return Boxing.boxBoolean(z2);
                }
                return Boxing.boxBoolean(z);
            }
            i2 = sportRecordViewModel$updateExerciseIntensity$12.I$1;
            i = sportRecordViewModel$updateExerciseIntensity$12.I$0;
            messageEvent = (MessageEvent) sportRecordViewModel$updateExerciseIntensity$12.L$4;
            builder3 = (WorkoutProto$sport_record_intensity_algo.Builder) sportRecordViewModel$updateExerciseIntensity$12.L$3;
            builder2 = (WorkoutProto$sport_record_intensity_cell.Builder) sportRecordViewModel$updateExerciseIntensity$12.L$2;
            builder = (WorkoutProto$sport_record_intensity_multi_cell.Builder) sportRecordViewModel$updateExerciseIntensity$12.L$1;
            exerciseIntensity2 = (ExerciseIntensity) sportRecordViewModel$updateExerciseIntensity$12.L$0;
            ResultKt.throwOnFailure(objE);
            z = false;
        }
        MessageEvent messageEvent3 = (MessageEvent) objE;
        WorkoutProto$sport_record_intensity_multi_cell_res from = WorkoutProto$sport_record_intensity_multi_cell_res.parseFrom(messageEvent3 != null ? messageEvent3.getData() : null);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        int resCode = from.getResCode();
        StringBuilder sb = new StringBuilder();
        z2 = true;
        sb.append("resResult code:");
        sb.append(resCode);
        f2b.c("SportRecordViewModel", sb.toString());
        if (from.getResCode() == 100000) {
            SportRecordRepository sportRecordRepository = this.sportRecordRepository;
            sportRecordViewModel$updateExerciseIntensity$12.L$0 = SpillingKt.nullOutSpilledVariable(exerciseIntensity2);
            sportRecordViewModel$updateExerciseIntensity$12.L$1 = SpillingKt.nullOutSpilledVariable(builder);
            sportRecordViewModel$updateExerciseIntensity$12.L$2 = SpillingKt.nullOutSpilledVariable(builder2);
            sportRecordViewModel$updateExerciseIntensity$12.L$3 = SpillingKt.nullOutSpilledVariable(builder3);
            sportRecordViewModel$updateExerciseIntensity$12.L$4 = SpillingKt.nullOutSpilledVariable(messageEvent);
            sportRecordViewModel$updateExerciseIntensity$12.L$5 = SpillingKt.nullOutSpilledVariable(from);
            sportRecordViewModel$updateExerciseIntensity$12.I$0 = i;
            sportRecordViewModel$updateExerciseIntensity$12.I$1 = i2;
            sportRecordViewModel$updateExerciseIntensity$12.label = 2;
            objE = sportRecordRepository.e(exerciseIntensity2, sportRecordViewModel$updateExerciseIntensity$12);
        }
        return Boxing.boxBoolean(z);
    }

    @Nullable
    public final Object g0(@NotNull ExerciseIntensity exerciseIntensity, @NotNull Continuation<? super Boolean> continuation) {
        return this.sportRecordRepository.e(exerciseIntensity, continuation);
    }

    @NotNull
    public final ExerciseIntensityRecordState h0(@NotNull OneTimeSport record) {
        Intrinsics.checkNotNullParameter(record, "record");
        ExerciseIntensityRecordState exerciseIntensityRecordStateB = B(record);
        this.exerciseIntensityRecordState.setValue(exerciseIntensityRecordStateB);
        return exerciseIntensityRecordStateB;
    }
}
