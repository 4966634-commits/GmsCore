package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.SparseArray;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/fuf;", "", "<init>", "()V", "", "sportMode", "e", "(I)Ljava/lang/Integer;", "d", "gameId", "c", "(I)I", "b", "Landroid/content/Context;", "context", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", "", "f", "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Ljava/lang/String;", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "sportNames", "sportIcons", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "defaultDrawable", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class fuf {

    @NotNull
    public static final fuf a = new fuf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final SparseArray<Integer> sportNames;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final SparseArray<Integer> sportIcons;

    /* renamed from: d, reason: from kotlin metadata */
    public static final int defaultDrawable;
    public static final int e;

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        sportNames = sparseArray;
        SparseArray<Integer> sparseArray2 = new SparseArray<>();
        sportIcons = sparseArray2;
        defaultDrawable = com.heytap.health.sport.R$drawable.sports_mode_ic_default;
        int i = com.heytap.health.sport.R$string.sports_sp_5km_relax_run;
        sparseArray.put(16, Integer.valueOf(i));
        sparseArray.put(18, Integer.valueOf(com.heytap.health.sport.R$string.settings_customize_sport_type_fat_run_outdoor));
        sparseArray.put(19, Integer.valueOf(com.heytap.health.sport.R$string.settings_customize_sport_type_indoor_fitness_walk));
        int i2 = com.heytap.health.sport.R$string.sports_sp_running_indoor;
        sparseArray.put(14, Integer.valueOf(i2));
        sparseArray.put(10, Integer.valueOf(i2));
        sparseArray.put(21, Integer.valueOf(i2));
        sparseArray.put(15, Integer.valueOf(i));
        sparseArray.put(17, Integer.valueOf(com.heytap.health.sport.R$string.settings_customize_sport_type_fat_run_indoor));
        int i3 = com.heytap.health.sport.R$string.sports_sp_running_outdoor;
        sparseArray.put(13, Integer.valueOf(i3));
        sparseArray.put(2, Integer.valueOf(i3));
        sparseArray.put(40, Integer.valueOf(com.heytap.health.sport.R$string.sports_run));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_sp_playground_run));
        sparseArray.put(1, Integer.valueOf(com.heytap.health.sport.R$string.settings_customize_sport_type_walk));
        sparseArray.put(41, Integer.valueOf(com.heytap.health.sport.R$string.sports_walk));
        sparseArray.put(22, Integer.valueOf(com.heytap.health.sport.R$string.sports_sp_marathon));
        sparseArray.put(36, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mountain_climbing));
        sparseArray.put(37, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_cross_country));
        sparseArray.put(127, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_stamina_testing1));
        sparseArray.put(35, Integer.valueOf(com.heytap.health.sport.R$string.fit_title_free_movement));
        sparseArray.put(33, Integer.valueOf(com.heytap.health.sport.R$string.fit_title_rowing_machine));
        sparseArray.put(32, Integer.valueOf(com.heytap.health.sport.R$string.record_title_elliptical_machine));
        sparseArray.put(31, Integer.valueOf(com.heytap.health.sport.R$string.record_title_badminton));
        sparseArray.put(34, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_list_title_indoor_bike));
        sparseArray.put(7, Integer.valueOf(com.heytap.health.sport.R$string.fit_title_pool_swim));
        sparseArray.put(3, Integer.valueOf(com.heytap.health.sport.R$string.settings_customize_sport_type_ride));
        sparseArray.put(8, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_8));
        sparseArray.put(201, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_201));
        sparseArray.put(202, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_202));
        sparseArray.put(204, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_204));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_232));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_234));
        sparseArray.put(205, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_205));
        sparseArray.put(206, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_206));
        sparseArray.put(207, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_207));
        sparseArray.put(208, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_208));
        sparseArray.put(209, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_209));
        sparseArray.put(210, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_210));
        sparseArray.put(211, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_211));
        sparseArray.put(213, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_213));
        sparseArray.put(214, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_214));
        sparseArray.put(215, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_215));
        sparseArray.put(216, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_216));
        sparseArray.put(217, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_217));
        sparseArray.put(218, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_218));
        sparseArray.put(219, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_219));
        sparseArray.put(220, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_220));
        sparseArray.put(222, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_222));
        sparseArray.put(223, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_223));
        sparseArray.put(224, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_224));
        sparseArray.put(225, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_225));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_227));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_228));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_229));
        sparseArray.put(230, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_230));
        sparseArray.put(42, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_42));
        int i4 = com.heytap.health.base.R$string.lib_base_yoga;
        sparseArray.put(12, Integer.valueOf(i4));
        sparseArray.put(107, Integer.valueOf(i4));
        sparseArray.put(301, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_301));
        sparseArray.put(302, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_302));
        sparseArray.put(303, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_303));
        sparseArray.put(304, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_304));
        sparseArray.put(305, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_305));
        sparseArray.put(306, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_306));
        sparseArray.put(307, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_307));
        sparseArray.put(308, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_308));
        sparseArray.put(309, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_309));
        sparseArray.put(310, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_310));
        sparseArray.put(311, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_311));
        sparseArray.put(312, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_312));
        sparseArray.put(313, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_313));
        sparseArray.put(401, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_401));
        sparseArray.put(402, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_402));
        sparseArray.put(403, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_403));
        sparseArray.put(404, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_404));
        sparseArray.put(405, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_405));
        sparseArray.put(406, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_406));
        sparseArray.put(407, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_407));
        sparseArray.put(408, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_408));
        sparseArray.put(409, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_409));
        sparseArray.put(410, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_410));
        sparseArray.put(501, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_501));
        sparseArray.put(502, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_502));
        sparseArray.put(503, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_503));
        sparseArray.put(504, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_504));
        sparseArray.put(505, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_505));
        sparseArray.put(506, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_506));
        sparseArray.put(601, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_601));
        sparseArray.put(602, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_602));
        sparseArray.put(603, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_603));
        sparseArray.put(604, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_604));
        sparseArray.put(605, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_605));
        sparseArray.put(606, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_606));
        sparseArray.put(607, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_607));
        sparseArray.put(608, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_608));
        sparseArray.put(609, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_609));
        sparseArray.put(610, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_610));
        sparseArray.put(611, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_611));
        sparseArray.put(612, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_612));
        sparseArray.put(613, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_613));
        sparseArray.put(701, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_701));
        sparseArray.put(702, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_702));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_703));
        sparseArray.put(704, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_704));
        sparseArray.put(705, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_705));
        sparseArray.put(706, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_706));
        sparseArray.put(707, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_707));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_801));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_802));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_803));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_804));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_805));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.ROWING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_806));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WATER_POLO_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_807));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DIVING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_808));
        sparseArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_open_water_swim));
        sparseArray.put(901, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_901));
        sparseArray.put(902, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_902));
        sparseArray.put(903, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_903));
        sparseArray.put(904, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_904));
        sparseArray.put(905, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_905));
        sparseArray.put(906, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_906));
        sparseArray.put(908, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_908));
        sparseArray.put(5, Integer.valueOf(com.heytap.health.sport.R$string.sports_record_mode_climb));
        sparseArray2.put(16, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_record_5km_relax_run_indoor));
        sparseArray2.put(18, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_record_fat_reduce_run_indoor));
        sparseArray2.put(19, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_ic_record_item_walk_indoor));
        int i5 = com.heytap.health.sport.R$drawable.sports_ic_record_item_run;
        sparseArray2.put(14, Integer.valueOf(i5));
        sparseArray2.put(10, Integer.valueOf(i5));
        sparseArray2.put(21, Integer.valueOf(i5));
        sparseArray2.put(15, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_record_5km_relax_run));
        sparseArray2.put(17, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_record_fat_reduce_run));
        int i6 = com.heytap.health.sport.R$drawable.sports_ic_record_item_run_outdoor;
        sparseArray2.put(13, Integer.valueOf(i6));
        sparseArray2.put(2, Integer.valueOf(i6));
        sparseArray2.put(40, Integer.valueOf(i6));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_playground_run));
        int i7 = com.heytap.health.sport.R$drawable.sports_ic_record_item_walk;
        sparseArray2.put(1, Integer.valueOf(i7));
        sparseArray2.put(41, Integer.valueOf(i7));
        sparseArray2.put(22, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_marathon));
        sparseArray2.put(36, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_mountain_climbing));
        sparseArray2.put(37, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_cross_country));
        sparseArray2.put(127, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_physical_testing));
        sparseArray2.put(35, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_free_training));
        sparseArray2.put(33, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_rowing_machine));
        sparseArray2.put(32, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_elliptical_machine));
        sparseArray2.put(31, Integer.valueOf(com.heytap.health.sport.R$drawable.record_icon_badminton));
        sparseArray2.put(34, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_indoor_motion_bike));
        sparseArray2.put(7, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_swim));
        sparseArray2.put(3, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_record_list_title_bike));
        sparseArray2.put(8, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_golf));
        sparseArray2.put(201, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_explosive_training));
        sparseArray2.put(202, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_back_training));
        sparseArray2.put(204, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_climber));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_stair_climber));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_treadmill_climb));
        sparseArray2.put(205, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_abdominal_training));
        sparseArray2.put(206, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_core_training));
        sparseArray2.put(207, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_fencing));
        sparseArray2.put(208, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_shoulder_training));
        sparseArray2.put(209, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_aerobics));
        sparseArray2.put(210, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_neck_training));
        sparseArray2.put(211, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_strength_training));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pro_strength_training));
        sparseArray2.put(213, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_agility_training));
        sparseArray2.put(214, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_balance_training));
        sparseArray2.put(215, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_boxing));
        sparseArray2.put(216, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_judo));
        sparseArray2.put(217, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_flexibility_training));
        sparseArray2.put(218, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_upper_limb_training));
        sparseArray2.put(219, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_shooting));
        sparseArray2.put(220, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_archery));
        sparseArray2.put(222, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_stepper));
        sparseArray2.put(223, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_taekwondo));
        sparseArray2.put(224, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tai_chi));
        sparseArray2.put(225, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_gymnastics));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_martial_arts));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_lower_limb_training));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_chest_training));
        sparseArray2.put(230, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_waist_training));
        int i8 = com.heytap.health.sport.R$drawable.sports_mode_ic_comp_physical_fit;
        sparseArray2.put(42, Integer.valueOf(i8));
        int i9 = com.heytap.health.sport.R$drawable.sports_mode_ic_yoga;
        sparseArray2.put(12, Integer.valueOf(i9));
        sparseArray2.put(107, Integer.valueOf(i9));
        sparseArray2.put(301, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_anusara));
        sparseArray2.put(302, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_ashtanga_yoga));
        sparseArray2.put(303, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_iyengar_yoga));
        sparseArray2.put(304, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_fly_yoga));
        sparseArray2.put(305, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_hatha_yoga));
        sparseArray2.put(306, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_aerial_yoga));
        sparseArray2.put(307, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_physiotherapy_yoga));
        sparseArray2.put(308, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_flow_yoga));
        sparseArray2.put(309, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_meditation));
        sparseArray2.put(310, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_vipassana_flow_yoga));
        sparseArray2.put(311, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pilates));
        sparseArray2.put(312, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_yin_yoga));
        sparseArray2.put(313, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pregnancy_yoga));
        sparseArray2.put(401, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_ballet));
        sparseArray2.put(402, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_disco));
        sparseArray2.put(403, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_belly_dance));
        sparseArray2.put(404, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_square_dance));
        sparseArray2.put(405, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_waltz));
        sparseArray2.put(406, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_street_dance));
        sparseArray2.put(407, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_jazz));
        sparseArray2.put(408, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_latin_dance));
        sparseArray2.put(409, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tango));
        sparseArray2.put(410, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tap_dance));
        sparseArray2.put(501, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_bungee_jumping));
        sparseArray2.put(502, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_skateboard));
        sparseArray2.put(503, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_roller_skating));
        sparseArray2.put(504, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_rock_climbing));
        sparseArray2.put(505, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_parkour));
        sparseArray2.put(506, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_on_foot));
        sparseArray2.put(601, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_cricket));
        sparseArray2.put(602, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_baseball));
        sparseArray2.put(603, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_american_football));
        sparseArray2.put(604, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_basketball));
        sparseArray2.put(605, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_softball));
        sparseArray2.put(606, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_croquet));
        sparseArray2.put(607, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_volleyball));
        sparseArray2.put(608, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pingpong));
        sparseArray2.put(609, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_hockey));
        sparseArray2.put(610, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tennis));
        sparseArray2.put(611, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_football));
        sparseArray2.put(612, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_pickleball));
        sparseArray2.put(613, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_padel_tennis));
        sparseArray2.put(701, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_curling));
        sparseArray2.put(702, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_puck));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_biathlon));
        sparseArray2.put(704, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_skate));
        sparseArray2.put(705, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_ski));
        sparseArray2.put(706, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_snow_car));
        sparseArray2.put(707, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_sled));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_surf));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_sailboat));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_motorboat));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_kayaking));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_drifting));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.ROWING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_rowing));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.WATER_POLO_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_water_polo));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DIVING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_diving));
        sparseArray2.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_open_water_swim));
        sparseArray2.put(901, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_tug_of_war));
        sparseArray2.put(902, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_fly_a_kite));
        sparseArray2.put(903, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_darts));
        sparseArray2.put(904, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_frisbee));
        sparseArray2.put(905, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_walk_the_dog));
        sparseArray2.put(906, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_horse_riding));
        sparseArray2.put(908, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_rope_skipping));
        sparseArray2.put(44, Integer.valueOf(i6));
        sparseArray2.put(43, Integer.valueOf(i5));
        sparseArray2.put(290, Integer.valueOf(i8));
        sparseArray2.put(38, Integer.valueOf(com.heytap.health.sport.R$drawable.lib_game_avatar_default));
        sparseArray2.put(9, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_fitness));
        sparseArray2.put(5, Integer.valueOf(com.heytap.health.sport.R$drawable.sports_mode_ic_climb));
        int i10 = com.heytap.health.sport.R$drawable.sports_mode_ic_custom_sports;
        sparseArray2.put(1001, Integer.valueOf(i10));
        sparseArray2.put(1002, Integer.valueOf(i10));
        sparseArray2.put(1003, Integer.valueOf(i10));
        e = 8;
    }

    @JvmStatic
    public static final int c(int gameId) {
        if (gameId != 1 && gameId != 2 && gameId != 3 && gameId != 4 && gameId == 5) {
            return com.heytap.health.sport.R$string.lib_core_his_record_titles_games;
        }
        return com.heytap.health.sport.R$string.lib_core_his_record_titles_games;
    }

    @JvmStatic
    @Nullable
    public static final Integer d(int sportMode) {
        return sportIcons.get(sportMode);
    }

    @JvmStatic
    @Nullable
    public static final Integer e(int sportMode) {
        return sportNames.get(sportMode);
    }

    public final int a() {
        return defaultDrawable;
    }

    public final int b(int gameId) {
        return com.heytap.health.sport.R$drawable.lib_game_avatar_default;
    }

    @NotNull
    public final String f(@NotNull Context context, @NotNull TrackMetadataStat record) {
        String sportName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        if (Intrinsics.areEqual(record.getDeviceCategory(), o56.i) && (sportName = record.getSportName()) != null && sportName.length() != 0) {
            String sportName2 = record.getSportName();
            Intrinsics.checkNotNullExpressionValue(sportName2, "getSportName(...)");
            return sportName2;
        }
        int sportMode = record.getSportMode();
        String sportName3 = record.getSportName();
        Integer numE = e(sportMode);
        if (numE != null) {
            sportName3 = context.getString(numE.intValue());
        }
        if (bfk.f(sportMode)) {
            RunExtra runExtra = (RunExtra) nk8.a(record.getRunExtra(), RunExtra.class);
            if (runExtra != null) {
                sportName3 = context.getString(c(runExtra.getGameId()));
            }
        } else if (bfk.b(sportMode) && (sportName3 == null || sportName3.length() == 0)) {
            sportName3 = context.getString(com.heytap.health.sport.R$string.sport_his_record_title_exclusive_custom_sports);
        }
        return (sportName3 == null || sportName3.length() == 0) ? "--" : sportName3;
    }
}
