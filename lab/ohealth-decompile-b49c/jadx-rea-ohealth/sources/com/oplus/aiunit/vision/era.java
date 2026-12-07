package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class era extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("lap", 19);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.MESSAGE_INDEX;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7(NotificationCompat.CATEGORY_EVENT, 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT));
        m4cVar.a(new yk7("event_type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT_TYPE));
        m4cVar.a(new yk7("start_time", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.SINT32;
        m4cVar.a(new yk7("start_position_lat", 3, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        m4cVar.a(new yk7("start_position_long", 4, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        m4cVar.a(new yk7("end_position_lat", 5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        m4cVar.a(new yk7("end_position_long", 6, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.UINT32;
        m4cVar.a(new yk7("total_elapsed_time", 7, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("total_timer_time", 8, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("total_distance", 9, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("total_cycles", 10, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type4));
        m4cVar.d.get(12).k.add(new dtl("total_strides", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides"));
        m4cVar.d.get(12).k.get(0).b(25, 1L);
        m4cVar.d.get(12).k.get(0).b(25, 11L);
        m4cVar.d.get(12).k.add(new dtl("total_strokes", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes"));
        m4cVar.d.get(12).k.get(1).b(25, 2L);
        m4cVar.d.get(12).k.get(1).b(25, 5L);
        m4cVar.d.get(12).k.get(1).b(25, 15L);
        m4cVar.d.get(12).k.get(1).b(25, 37L);
        Profile$Type profile$Type5 = Profile$Type.UINT16;
        m4cVar.a(new yk7("total_calories", 11, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type5));
        m4cVar.a(new yk7("total_fat_calories", 12, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type5));
        m4cVar.a(new yk7("avg_speed", 13, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type5));
        m4cVar.d.get(15).j.add(new dl7(110, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("max_speed", 14, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type5));
        m4cVar.d.get(16).j.add(new dl7(111, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type6 = Profile$Type.UINT8;
        m4cVar.a(new yk7("avg_heart_rate", 15, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type6));
        m4cVar.a(new yk7("max_heart_rate", 16, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type6));
        m4cVar.a(new yk7("avg_cadence", 17, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.d.get(19).k.add(new dtl("avg_running_cadence", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides/min"));
        m4cVar.d.get(19).k.get(0).b(25, 1L);
        m4cVar.a(new yk7("max_cadence", 18, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.d.get(20).k.add(new dtl("max_running_cadence", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strides/min"));
        m4cVar.d.get(20).k.get(0).b(25, 1L);
        m4cVar.a(new yk7("avg_power", 19, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("max_power", 20, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("total_ascent", 21, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("total_descent", 22, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("intensity", 23, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.INTENSITY));
        m4cVar.a(new yk7("lap_trigger", 24, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LAP_TRIGGER));
        m4cVar.a(new yk7("sport", 25, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("event_group", 26, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type6));
        m4cVar.a(new yk7("num_lengths", 32, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "lengths", false, profile$Type5));
        m4cVar.a(new yk7("normalized_power", 33, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("left_right_balance", 34, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LEFT_RIGHT_BALANCE_100));
        m4cVar.a(new yk7("first_length_index", 35, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_stroke_distance", 37, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("swim_stroke", 38, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SWIM_STROKE));
        m4cVar.a(new yk7("sub_sport", 39, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        m4cVar.a(new yk7("num_active_lengths", 40, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "lengths", false, profile$Type5));
        m4cVar.a(new yk7("total_work", 41, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "J", false, profile$Type4));
        m4cVar.a(new yk7("avg_altitude", 42, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.d.get(38).j.add(new dl7(112, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("max_altitude", 43, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.d.get(39).j.add(new dl7(114, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("gps_accuracy", 44, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type6));
        Profile$Type profile$Type7 = Profile$Type.SINT16;
        m4cVar.a(new yk7("avg_grade", 45, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type7));
        m4cVar.a(new yk7("avg_pos_grade", 46, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type7));
        m4cVar.a(new yk7("avg_neg_grade", 47, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type7));
        m4cVar.a(new yk7("max_pos_grade", 48, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type7));
        m4cVar.a(new yk7("max_neg_grade", 49, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type7));
        Profile$Type profile$Type8 = Profile$Type.SINT8;
        m4cVar.a(new yk7("avg_temperature", 50, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type8));
        m4cVar.a(new yk7("max_temperature", 51, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type8));
        m4cVar.a(new yk7("total_moving_time", 52, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("avg_pos_vertical_speed", 53, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type7));
        m4cVar.a(new yk7("avg_neg_vertical_speed", 54, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type7));
        m4cVar.a(new yk7("max_pos_vertical_speed", 55, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type7));
        m4cVar.a(new yk7("max_neg_vertical_speed", 56, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type7));
        m4cVar.a(new yk7("time_in_hr_zone", 57, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("time_in_speed_zone", 58, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("time_in_cadence_zone", 59, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("time_in_power_zone", 60, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("repetition_num", 61, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("min_altitude", 62, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.d.get(58).j.add(new dl7(113, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7(DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE, 63, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type6));
        m4cVar.a(new yk7("wkt_step_index", 71, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("opponent_score", 74, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("stroke_count", 75, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type5));
        m4cVar.a(new yk7("zone_count", 76, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type5));
        m4cVar.a(new yk7("avg_vertical_oscillation", 77, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type5));
        m4cVar.a(new yk7("avg_stance_time_percent", 78, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_stance_time", 79, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type5));
        m4cVar.a(new yk7("avg_fractional_cadence", 80, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.a(new yk7("max_fractional_cadence", 81, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.a(new yk7("total_fractional_cycles", 82, 2, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type6));
        m4cVar.a(new yk7("player_score", 83, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_total_hemoglobin_conc", 84, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type5));
        m4cVar.a(new yk7("min_total_hemoglobin_conc", 85, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type5));
        m4cVar.a(new yk7("max_total_hemoglobin_conc", 86, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g/dL", false, profile$Type5));
        m4cVar.a(new yk7("avg_saturated_hemoglobin_percent", 87, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type5));
        m4cVar.a(new yk7("min_saturated_hemoglobin_percent", 88, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type5));
        m4cVar.a(new yk7("max_saturated_hemoglobin_percent", 89, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type5));
        m4cVar.a(new yk7("avg_left_torque_effectiveness", 91, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("avg_right_torque_effectiveness", 92, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("avg_left_pedal_smoothness", 93, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("avg_right_pedal_smoothness", 94, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("avg_combined_pedal_smoothness", 95, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("time_standing", 98, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type4));
        m4cVar.a(new yk7("stand_count", 99, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_left_pco", 100, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type8));
        m4cVar.a(new yk7("avg_right_pco", 101, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type8));
        m4cVar.a(new yk7("avg_left_power_phase", 102, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type6));
        m4cVar.a(new yk7("avg_left_power_phase_peak", 103, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type6));
        m4cVar.a(new yk7("avg_right_power_phase", 104, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type6));
        m4cVar.a(new yk7("avg_right_power_phase_peak", 105, 2, 0.7111111d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type6));
        m4cVar.a(new yk7("avg_power_position", 106, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("max_power_position", 107, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("avg_cadence_position", 108, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.a(new yk7("max_cadence_position", 109, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type6));
        m4cVar.a(new yk7("enhanced_avg_speed", 110, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("enhanced_max_speed", 111, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("enhanced_avg_altitude", 112, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("enhanced_min_altitude", 113, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("enhanced_max_altitude", 114, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("avg_lev_motor_power", 115, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("max_lev_motor_power", 116, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type5));
        m4cVar.a(new yk7("lev_battery_consumption", 117, 2, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type6));
        m4cVar.a(new yk7("avg_vertical_ratio", 118, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_stance_time_balance", 119, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type5));
        m4cVar.a(new yk7("avg_step_length", 120, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mm", false, profile$Type5));
        m4cVar.a(new yk7("avg_vam", 121, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type5));
        m4cVar.a(new yk7("avg_depth", 122, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("max_depth", 123, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("min_temperature", 124, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type8));
        m4cVar.a(new yk7("enhanced_avg_respiration_rate", TsExtractor.TS_STREAM_TYPE_DTS_HD, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type5));
        m4cVar.a(new yk7("enhanced_max_respiration_rate", 137, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type5));
        m4cVar.a(new yk7("avg_respiration_rate", 147, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type6));
        m4cVar.d.get(111).j.add(new dl7(TsExtractor.TS_STREAM_TYPE_DTS_HD, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("max_respiration_rate", Opcodes.LCMP, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type6));
        m4cVar.d.get(112).j.add(new dl7(137, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type9 = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("total_grit", Opcodes.FCMPL, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kGrit", false, profile$Type9));
        m4cVar.a(new yk7("total_flow", 150, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Flow", false, profile$Type9));
        m4cVar.a(new yk7("jump_count", 151, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("avg_grit", 153, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kGrit", false, profile$Type9));
        m4cVar.a(new yk7("avg_flow", Opcodes.IFNE, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Flow", false, profile$Type9));
        m4cVar.a(new yk7("total_fractional_ascent", 156, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type6));
        m4cVar.a(new yk7("total_fractional_descent", 157, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type6));
        m4cVar.a(new yk7("avg_core_temperature", Opcodes.IFLE, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type5));
        m4cVar.a(new yk7("min_core_temperature", Opcodes.IF_ICMPEQ, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type5));
        m4cVar.a(new yk7("max_core_temperature", Opcodes.IF_ICMPNE, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type5));
    }

    public era() {
        super(zd7.b(19));
    }

    public void h(Integer num) {
        f(254, 0, num, 65535);
    }

    public void i(d55 d55Var) {
        f(2, 0, d55Var.h(), 65535);
    }

    public void j(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }

    public void k(Float f) {
        f(9, 0, f, 65535);
    }

    public void l(Float f) {
        f(7, 0, f, 65535);
    }

    public void m(Float f) {
        f(8, 0, f, 65535);
    }
}
