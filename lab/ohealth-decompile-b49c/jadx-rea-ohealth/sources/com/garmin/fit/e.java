package com.garmin.fit;

import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.d55;
import com.oplus.aiunit.vision.dl7;
import com.oplus.aiunit.vision.dtl;
import com.oplus.aiunit.vision.m4c;
import com.oplus.aiunit.vision.yk7;
import com.oplus.aiunit.vision.zd7;

/* loaded from: classes9.dex */
public class e extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("session", 18);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7(NotificationCompat.CATEGORY_EVENT, 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT));
        m4cVar.a(new yk7("event_type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT_TYPE));
        m4cVar.a(new yk7("start_time", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.SINT32;
        m4cVar.a(new yk7("start_position_lat", 3, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("start_position_long", 4, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("sport", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 6, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        Profile$Type profile$Type3 = Profile$Type.UINT32;
        m4cVar.a(new yk7("total_elapsed_time", 7, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("total_timer_time", 8, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("total_distance", 9, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("total_cycles", 10, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type3));
        m4cVar.d.get(12).k.add(new dtl("total_strides", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides"));
        m4cVar.d.get(12).k.get(0).b(5, 1L);
        m4cVar.d.get(12).k.get(0).b(5, 11L);
        m4cVar.d.get(12).k.add(new dtl("total_strokes", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes"));
        m4cVar.d.get(12).k.get(1).b(5, 2L);
        m4cVar.d.get(12).k.get(1).b(5, 5L);
        m4cVar.d.get(12).k.get(1).b(5, 15L);
        m4cVar.d.get(12).k.get(1).b(5, 37L);
        Profile$Type profile$Type4 = Profile$Type.UINT16;
        m4cVar.a(new yk7("total_calories", 11, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type4));
        m4cVar.a(new yk7("total_fat_calories", 13, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type4));
        m4cVar.a(new yk7("avg_speed", 14, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.d.get(15).j.add(new dl7(124, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("max_speed", 15, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.d.get(16).j.add(new dl7(125, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type5 = Profile$Type.UINT8;
        m4cVar.a(new yk7("avg_heart_rate", 16, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type5));
        m4cVar.a(new yk7("max_heart_rate", 17, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type5));
        m4cVar.a(new yk7("avg_cadence", 18, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.d.get(19).k.add(new dtl("avg_running_cadence", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides/min"));
        m4cVar.d.get(19).k.get(0).b(5, 1L);
        m4cVar.a(new yk7("max_cadence", 19, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.d.get(20).k.add(new dtl("max_running_cadence", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides/min"));
        m4cVar.d.get(20).k.get(0).b(5, 1L);
        m4cVar.a(new yk7("avg_power", 20, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("max_power", 21, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("total_ascent", 22, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("total_descent", 23, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("total_training_effect", 24, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("first_lap_index", 25, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("num_laps", 26, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("event_group", 27, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("trigger", 28, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SESSION_TRIGGER));
        m4cVar.a(new yk7("nec_lat", 29, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("nec_long", 30, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("swc_lat", 31, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("swc_long", 32, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("num_lengths", 33, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "lengths", false, profile$Type4));
        m4cVar.a(new yk7("normalized_power", 34, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("training_stress_score", 35, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "tss", false, profile$Type4));
        m4cVar.a(new yk7("intensity_factor", 36, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "if", false, profile$Type4));
        m4cVar.a(new yk7("left_right_balance", 37, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LEFT_RIGHT_BALANCE_100));
        m4cVar.a(new yk7("end_position_lat", 38, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("end_position_long", 39, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("avg_stroke_count", 41, 134, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes/lap", false, profile$Type3));
        m4cVar.a(new yk7("avg_stroke_distance", 42, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("swim_stroke", 43, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "swim_stroke", false, Profile$Type.SWIM_STROKE));
        m4cVar.a(new yk7("pool_length", 44, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("threshold_power", 45, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("pool_length_unit", 46, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DISPLAY_MEASURE));
        m4cVar.a(new yk7("num_active_lengths", 47, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "lengths", false, profile$Type4));
        m4cVar.a(new yk7("total_work", 48, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "J", false, profile$Type3));
        m4cVar.a(new yk7("avg_altitude", 49, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.d.get(49).j.add(new dl7(126, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("max_altitude", 50, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.d.get(50).j.add(new dl7(128, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("gps_accuracy", 51, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        Profile$Type profile$Type6 = Profile$Type.SINT16;
        m4cVar.a(new yk7("avg_grade", 52, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type6));
        m4cVar.a(new yk7("avg_pos_grade", 53, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type6));
        m4cVar.a(new yk7("avg_neg_grade", 54, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type6));
        m4cVar.a(new yk7("max_pos_grade", 55, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type6));
        m4cVar.a(new yk7("max_neg_grade", 56, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type6));
        Profile$Type profile$Type7 = Profile$Type.SINT8;
        m4cVar.a(new yk7("avg_temperature", 57, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type7));
        m4cVar.a(new yk7("max_temperature", 58, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type7));
        m4cVar.a(new yk7("total_moving_time", 59, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("avg_pos_vertical_speed", 60, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type6));
        m4cVar.a(new yk7("avg_neg_vertical_speed", 61, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type6));
        m4cVar.a(new yk7("max_pos_vertical_speed", 62, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type6));
        m4cVar.a(new yk7("max_neg_vertical_speed", 63, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type6));
        m4cVar.a(new yk7(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE, 64, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type5));
        m4cVar.a(new yk7("time_in_hr_zone", 65, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("time_in_speed_zone", 66, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("time_in_cadence_zone", 67, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("time_in_power_zone", 68, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("avg_lap_time", 69, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("best_lap_index", 70, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("min_altitude", 71, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.d.get(71).j.add(new dl7(127, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("player_score", 82, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("opponent_score", 83, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        Profile$Type profile$Type8 = Profile$Type.STRING;
        m4cVar.a(new yk7("opponent_name", 84, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type8));
        m4cVar.a(new yk7("stroke_count", 85, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type4));
        m4cVar.a(new yk7("zone_count", 86, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type4));
        m4cVar.a(new yk7("max_ball_speed", 87, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("avg_ball_speed", 88, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("avg_vertical_oscillation", 89, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type4));
        m4cVar.a(new yk7("avg_stance_time_percent", 90, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type4));
        m4cVar.a(new yk7("avg_stance_time", 91, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type4));
        m4cVar.a(new yk7("avg_fractional_cadence", 92, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.a(new yk7("max_fractional_cadence", 93, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.a(new yk7("total_fractional_cycles", 94, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type5));
        m4cVar.a(new yk7("avg_total_hemoglobin_conc", 95, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type4));
        m4cVar.a(new yk7("min_total_hemoglobin_conc", 96, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type4));
        m4cVar.a(new yk7("max_total_hemoglobin_conc", 97, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type4));
        m4cVar.a(new yk7("avg_saturated_hemoglobin_percent", 98, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type4));
        m4cVar.a(new yk7("min_saturated_hemoglobin_percent", 99, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type4));
        m4cVar.a(new yk7("max_saturated_hemoglobin_percent", 100, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type4));
        m4cVar.a(new yk7("avg_left_torque_effectiveness", 101, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_right_torque_effectiveness", 102, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_left_pedal_smoothness", 103, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_right_pedal_smoothness", 104, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_combined_pedal_smoothness", 105, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("sport_profile_name", 110, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type8));
        m4cVar.a(new yk7("sport_index", 111, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("time_standing", 112, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("stand_count", 113, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("avg_left_pco", 114, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type7));
        m4cVar.a(new yk7("avg_right_pco", 115, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type7));
        m4cVar.a(new yk7("avg_left_power_phase", 116, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type5));
        m4cVar.a(new yk7("avg_left_power_phase_peak", 117, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type5));
        m4cVar.a(new yk7("avg_right_power_phase", 118, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type5));
        m4cVar.a(new yk7("avg_right_power_phase_peak", 119, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type5));
        m4cVar.a(new yk7("avg_power_position", 120, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("max_power_position", 121, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("avg_cadence_position", 122, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.a(new yk7("max_cadence_position", 123, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type5));
        m4cVar.a(new yk7("enhanced_avg_speed", 124, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("enhanced_max_speed", 125, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("enhanced_avg_altitude", 126, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("enhanced_min_altitude", 127, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("enhanced_max_altitude", 128, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("avg_lev_motor_power", 129, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("max_lev_motor_power", 130, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type4));
        m4cVar.a(new yk7("lev_battery_consumption", FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_vertical_ratio", 132, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type4));
        m4cVar.a(new yk7("avg_stance_time_balance", FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type4));
        m4cVar.a(new yk7("avg_step_length", 134, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type4));
        m4cVar.a(new yk7("total_anaerobic_training_effect", 137, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_vam", 139, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("avg_depth", 140, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("max_depth", DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("surface_interval", 142, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type3));
        m4cVar.a(new yk7("start_cns", 143, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("end_cns", NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("start_n2", NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type4));
        m4cVar.a(new yk7("end_n2", 146, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type4));
        m4cVar.a(new yk7("avg_respiration_rate", 147, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.d.get(130).j.add(new dl7(169, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("max_respiration_rate", Opcodes.LCMP, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.d.get(FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE).j.add(new dl7(FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("min_respiration_rate", Opcodes.FCMPL, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.d.get(132).j.add(new dl7(180, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("min_temperature", 150, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type7));
        m4cVar.a(new yk7("o2_toxicity", 155, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "OTUs", false, profile$Type4));
        m4cVar.a(new yk7("dive_number", 156, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("training_load_peak", 168, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 65536.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("enhanced_avg_respiration_rate", 169, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type4));
        m4cVar.a(new yk7("enhanced_max_respiration_rate", FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type4));
        m4cVar.a(new yk7("enhanced_min_respiration_rate", 180, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        Profile$Type profile$Type9 = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("total_grit", 181, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kGrit", false, profile$Type9));
        m4cVar.a(new yk7("total_flow", 182, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Flow", false, profile$Type9));
        m4cVar.a(new yk7("jump_count", 183, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("avg_grit", FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kGrit", false, profile$Type9));
        m4cVar.a(new yk7("avg_flow", 187, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Flow", false, profile$Type9));
        m4cVar.a(new yk7("workout_feel", 192, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("workout_rpe", 193, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_spo2", 194, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7(DBPhysicalMentalStat.AVG_STRESS, FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("sdrr_hrv", FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mS", false, profile$Type5));
        m4cVar.a(new yk7("rmssd_hrv", 198, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mS", false, profile$Type5));
        m4cVar.a(new yk7("total_fractional_ascent", 199, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("total_fractional_descent", 200, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("avg_core_temperature", 208, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type4));
        m4cVar.a(new yk7("min_core_temperature", 209, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type4));
        m4cVar.a(new yk7("max_core_temperature", 210, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type4));
    }

    public e() {
        super(zd7.b(18));
    }

    public void h(Short sh) {
        f(18, 0, sh, 65535);
    }

    public void i(Short sh) {
        f(16, 0, sh, 65535);
    }

    public void j(Float f) {
        f(14, 0, f, 65535);
    }

    public void k(Integer num) {
        f(25, 0, num, 65535);
    }

    public void l(Short sh) {
        f(17, 0, sh, 65535);
    }

    public void m(Integer num) {
        f(254, 0, num, 65535);
    }

    public void n(Integer num) {
        f(26, 0, num, 65535);
    }

    public void o(Sport sport) {
        f(5, 0, Short.valueOf(sport.value), 65535);
    }

    public void p(d55 d55Var) {
        f(2, 0, d55Var.h(), 65535);
    }

    public void q(SubSport subSport) {
        f(6, 0, Short.valueOf(subSport.value), 65535);
    }

    public void r(int i, Float f) {
        f(65, i, f, 65535);
    }

    public void s(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }

    public void t(Integer num) {
        f(22, 0, num, 65535);
    }

    public void u(Integer num) {
        f(11, 0, num, 65535);
    }

    public void v(Float f) {
        f(9, 0, f, 65535);
    }

    public void w(Float f) {
        f(7, 0, f, 65535);
    }

    public void x(Float f) {
        f(8, 0, f, 65535);
    }
}
